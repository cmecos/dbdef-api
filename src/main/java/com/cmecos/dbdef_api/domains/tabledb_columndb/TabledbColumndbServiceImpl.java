package com.cmecos.dbdef_api.domains.tabledb_columndb;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.columndb.ColumndbRepository;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndb;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndbRepository;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb.TabledbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * TabledbColumndb Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class TabledbColumndbServiceImpl implements TabledbColumndbService {

  private static final String TABLEDB_ID = "tabledbId";
  private static final String COLUMNDB_ID = "columndbId";
  
  private final TabledbColumndbRepository tabledbColumndbRepository;
  private final TabledbRepository tabledbRepository;
  private final ColumndbRepository columndbRepository;
  private final IndexdbColumndbRepository indexdbColumndbRepository;
  private final TabledbColumndbAssembler tabledbColumndbAssembler;
  private final PagedResourcesAssembler<TabledbColumndb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<TabledbColumndbDTO> findAll(final Pageable pageable) {
    // Find entity
    Page<TabledbColumndb> entities = tabledbColumndbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, tabledbColumndbAssembler);
  }

  /**
   * find by id.
   * 
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public TabledbColumndbDTO findById(final Long tabledbId, final Long columndbId) {
    // Find entity
    TabledbColumndb entity = getTabledbColumndb(tabledbId, columndbId);
    // Entity to DTO mapping
    return tabledbColumndbAssembler.toModel(entity);
  }

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  @Override
  @Transactional
  public TabledbColumndbDTO create(final TabledbColumndbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    TabledbColumndb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    tabledbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    tabledbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return tabledbColumndbAssembler.toModel(entity);
  }

  /**
   * update.
   * 
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  @Override
  @Transactional
  public TabledbColumndbDTO update(
      final Long tabledbId, 
      final Long columndbId,
      final TabledbColumndbDTO dto,
      final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    TabledbColumndb entity = getTabledbColumndb(tabledbId, columndbId);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    tabledbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    tabledbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return tabledbColumndbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public TabledbColumndbDTO delete(final Long tabledbId, final Long columndbId) {
    // Find entity
    TabledbColumndb entity = getTabledbColumndb(tabledbId, columndbId);
    // Check reference
    checkReferences(entity);
    // delete entity
    tabledbColumndbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return tabledbColumndbAssembler.toModel(entity);
  }


  private TabledbColumndb getTabledbColumndb(final Long tabledbId, final Long columndbId) {
    return tabledbColumndbRepository.findById(tabledbId, columndbId).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, TabledbColumndb.class.getSimpleName())
            .addArgument(TABLEDB_ID, tabledbId.toString())
            .addArgument(COLUMNDB_ID, columndbId.toString())));
  }

  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Columndb getColumndb(final Long id) {
    return columndbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Columndb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private TabledbColumndb checkCreateConstraints(final TabledbColumndbDTO dto) {
    // Check foreign keys
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    Columndb columndb = getColumndb(dto.getColumndbId());
    // Check unique keys
    checkUniqueId(tabledb, columndb);
    checkUniqueTabledbIdAndPosition(dto, tabledb);
    // Check data validation
    checkDataValidation(tabledb, columndb);

    // Create entity with fks
    return TabledbColumndb.builder()
        .id(new TabledbColumndbKey(tabledb.getId(), columndb.getId()))
        .tabledb(tabledb)
        .columndb(columndb)
        .build();
  }

  private TabledbColumndb checkUpdateConstraints(final TabledbColumndbDTO dto, final TabledbColumndb entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getPosition().equals(dto.getPosition())) {
      checkUniqueTabledbIdAndPosition(dto, entity.getTabledb());
    }
    // update entity with fks
    return entity;
  }

  private void checkUniqueId(final Tabledb tabledb, final Columndb columndb) {
    if (tabledbColumndbRepository.existsById(new TabledbColumndbKey(tabledb.getId(), columndb.getId()))) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, TabledbColumndb.class.getSimpleName())
          .addArgument(TABLEDB_ID, tabledb.getId().toString())
          .addArgument(COLUMNDB_ID, columndb.getId().toString()));
    }
  }

  private void checkUniqueTabledbIdAndPosition(final TabledbColumndbDTO dto, final Tabledb tabledb) {
    if (tabledbColumndbRepository.existsByTabledbIdAndPosition(tabledb.getId(), dto.getPosition())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, TabledbColumndb.class.getSimpleName())
          .addArgument(TABLEDB_ID, tabledb.getId().toString())
          .addArgument("position", dto.getPosition().toString()));
    }
  }

  private void checkDataValidation(final Tabledb tabledb, final Columndb columndb) {
    if (!tabledb.getApplication().equals(columndb.getApplication())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.DIFF_APPS)
      .addArgument(TABLEDB_ID, tabledb.getId().toString())
      .addArgument("application", tabledb.getApplication().getCode())
      .addArgument(COLUMNDB_ID, columndb.getId().toString())
      .addArgument("application", columndb.getApplication().getCode()));
    }
  }

  private void checkReferences(final TabledbColumndb entity) {
    // indexdbColumndb
    if (indexdbColumndbRepository.existsByTabledbAndColumndb(entity.getTabledb(), entity.getColumndb())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, TabledbColumndb.class.getSimpleName())
          .addArgument(TABLEDB_ID, entity.getTabledb().getId().toString())
          .addArgument(COLUMNDB_ID, entity.getColumndb().getId().toString())
          .addArgument(MsgConst.ENTITY_REF, IndexdbColumndb.class.getSimpleName()));
    }
  }
}