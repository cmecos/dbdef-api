package com.cmecos.dbdef_api.domains.foreingdb_columndb;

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
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.foreingdb.ForeingdbRepository;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb.TabledbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * IndexdbColumndb Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class ForeingdbColumndbServiceImpl implements ForeingdbColumndbService {

  private static final String FOREING_ID = "foreingdbId";
  private static final String TABLEDB_ID = "tabledbId";
  private static final String COLUMNDB_ID = "columndbId";

  private final ForeingdbColumndbRepository foreingdbColumndbRepository;
  private final ForeingdbRepository foreingdbRepository;
  private final TabledbRepository tabledbRepository;
  private final ColumndbRepository columndbRepository;
  private final ForeingdbColumndbAssembler foreingdbColumndbAssembler;
  private final PagedResourcesAssembler<ForeingdbColumndb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable      pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<ForeingdbColumndbDTO> findAll(final Pageable pageable) {
    // Find entity
    Page<ForeingdbColumndb> entities = foreingdbColumndbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, foreingdbColumndbAssembler);
  }


  /**
   * find by id.
   * 
   * @param foreingdbId indexdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public ForeingdbColumndbDTO findById(final Long foreingdbId, final Long tabledbId, final Long columndbId) {
    // Find entity
    ForeingdbColumndb entity = getForeingdbColumndb(foreingdbId, tabledbId, columndbId);
    // Entity to DTO mapping
    return foreingdbColumndbAssembler.toModel(entity);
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
  public ForeingdbColumndbDTO create(final ForeingdbColumndbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    ForeingdbColumndb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    foreingdbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    foreingdbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return foreingdbColumndbAssembler.toModel(entity);
  }

  /**
   * update.
   * 
   * @param foreingdbId indexdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @param dto         DTO entity.
   * @param result      binding result of the DTO.
   * @return DTO of the updated entity.
   */
  @Override
  @Transactional
  public ForeingdbColumndbDTO update(
      final Long foreingdbId,
      final Long tabledbId,
      final Long columndbId,
      final ForeingdbColumndbDTO dto,
      final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    ForeingdbColumndb entity = getForeingdbColumndb(foreingdbId, tabledbId, columndbId);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    foreingdbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    foreingdbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return foreingdbColumndbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param foreingdbId indexdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public ForeingdbColumndbDTO delete(final Long foreingdbId, final Long tabledbId, final Long columndbId) {
    // Find entity
    ForeingdbColumndb entity = getForeingdbColumndb(foreingdbId, tabledbId, columndbId);
    // Check reference
    checkReferences(entity);
    // delete entity
    foreingdbColumndbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return foreingdbColumndbAssembler.toModel(entity);
  }

  private ForeingdbColumndb getForeingdbColumndb(final Long foreingdbId, final Long tabledbId, final Long columndbId) {
    return foreingdbColumndbRepository.findById(foreingdbId, tabledbId, columndbId).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, ForeingdbColumndb.class.getSimpleName())
            .addArgument(FOREING_ID, foreingdbId.toString())
            .addArgument(TABLEDB_ID, tabledbId.toString())
            .addArgument(COLUMNDB_ID, columndbId.toString())));
  }

  private Foreingdb getForeingdb(final Long id) {
    return foreingdbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Foreingdb.class.getSimpleName())
            .addArgument(FOREING_ID, id.toString())));
  }

  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument(TABLEDB_ID, id.toString())));
  }

  private Columndb getColumndb(final Long id) {
    return columndbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Columndb.class.getSimpleName())
            .addArgument(COLUMNDB_ID, id.toString())));
  }

  private ForeingdbColumndb checkCreateConstraints(final ForeingdbColumndbDTO dto) {
    // Check foreign keys
    Foreingdb foreingdb = getForeingdb(dto.getForeingdbId());
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    Columndb columndb = getColumndb(dto.getColumndbId());
    Tabledb fkTabledb = getTabledb(dto.getFkTabledbId());
    Columndb fkColumndb = getColumndb(dto.getFkColumndbId());
    // Check unique keys
    checkUniqueId(foreingdb, tabledb, columndb);
    checkUniqueIndexdbIdAndPosition(dto, foreingdb);
    // Create entity with fks
    return ForeingdbColumndb.builder()
        .id(new ForeingdbColumndbKey(foreingdb.getId(), tabledb.getId(), columndb.getId()))
        .foreingdb(foreingdb)
        .tabledb(tabledb)
        .columndb(columndb)
        .fkTabledb(fkTabledb)
        .fkColumndb(fkColumndb)
        .build();
  }

  private ForeingdbColumndb checkUpdateConstraints(final ForeingdbColumndbDTO dto, final ForeingdbColumndb entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getPosition().equals(dto.getPosition())) {
      checkUniqueIndexdbIdAndPosition(dto, entity.getForeingdb());
    }
    // update entity with fks // no fks for update
    return entity;
  }

  private void checkUniqueId(final Foreingdb foreingdb, final Tabledb tabledb, final Columndb columndb) {
    if (foreingdbColumndbRepository.existsById(new ForeingdbColumndbKey(foreingdb.getId(), tabledb.getId(), columndb.getId()))) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, ForeingdbColumndb.class.getSimpleName())
          .addArgument(FOREING_ID, foreingdb.getId().toString())
          .addArgument(TABLEDB_ID, tabledb.getId().toString())
          .addArgument(COLUMNDB_ID, columndb.getId().toString()));
    }
  }

  private void checkUniqueIndexdbIdAndPosition(final ForeingdbColumndbDTO dto, final Foreingdb foreingdb) {
    if (foreingdbColumndbRepository.existsByForeingdbIdAndPosition(foreingdb.getId(), dto.getPosition())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument(FOREING_ID, foreingdb.getId().toString())
          .addArgument("position", dto.getPosition().toString()));
    }
  }

  private void checkReferences(final ForeingdbColumndb entity) {
    // No reference
    if (entity == null) {
      // null
    }
  }
}