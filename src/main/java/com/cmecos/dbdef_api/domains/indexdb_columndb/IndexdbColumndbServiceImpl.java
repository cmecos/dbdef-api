package com.cmecos.dbdef_api.domains.indexdb_columndb;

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
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.indexdb.IndexdbRepository;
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
public class IndexdbColumndbServiceImpl implements IndexdbColumndbService {
  
  private static final String INDEXDB_ID = "indexdbId";
  private static final String TABLEDB_ID = "tabledbId";
  private static final String COLUMNDB_ID = "columndbId";

  private final IndexdbColumndbRepository indexdbColumndbRepository;
  private final IndexdbRepository indexdbRepository;
  private final TabledbRepository tabledbRepository;
  private final ColumndbRepository columndbRepository;
  private final IndexdbColumndbAssembler indexdbColumndbAssembler;
  private final PagedResourcesAssembler<IndexdbColumndb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<IndexdbColumndbDTO> findAll(final Pageable pageable) {
    // Find entity
    Page<IndexdbColumndb> entities = indexdbColumndbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, indexdbColumndbAssembler);
  }

  /**
   * find by id.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public IndexdbColumndbDTO findById(final Long indexdbId, final Long tabledbId, final Long columndbId) {
    // Find entity
    IndexdbColumndb entity = getIndexdbColumndb(indexdbId, tabledbId, columndbId);
    // Entity to DTO mapping
    return indexdbColumndbAssembler.toModel(entity);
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
  public IndexdbColumndbDTO create(final IndexdbColumndbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    IndexdbColumndb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    indexdbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    indexdbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return indexdbColumndbAssembler.toModel(entity);
  }

  /**
   * update.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  @Override
  @Transactional
  public IndexdbColumndbDTO update(
      final Long indexdbId,
      final Long tabledbId,
      final Long columndbId,
      final IndexdbColumndbDTO dto,
      final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    IndexdbColumndb entity = getIndexdbColumndb(indexdbId, tabledbId, columndbId);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    indexdbColumndbAssembler.toEntity(dto, entity);
    // Save entity
    indexdbColumndbRepository.save(entity);
    // Entity to DTO mapping
    return indexdbColumndbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public IndexdbColumndbDTO delete(
      final Long indexdbId,
      final Long tabledbId,
      final Long columndbId) {
    // Find entity
    IndexdbColumndb entity = getIndexdbColumndb(indexdbId, tabledbId, columndbId);
    // Check reference
    checkReferences(entity);
    // delete entity
    indexdbColumndbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return indexdbColumndbAssembler.toModel(entity);
  }


  private IndexdbColumndb getIndexdbColumndb(final Long indexdbId, final Long tabledbId, final Long columndbId) {
    return indexdbColumndbRepository.findById(indexdbId, tabledbId, columndbId).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, IndexdbColumndb.class.getSimpleName())
            .addArgument(INDEXDB_ID, indexdbId.toString())
            .addArgument(TABLEDB_ID, tabledbId.toString())
            .addArgument(COLUMNDB_ID, columndbId.toString())));
  }

  private Indexdb getIndexdb(final Long id) {
    return indexdbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Indexdb.class.getSimpleName())
            .addArgument(INDEXDB_ID, id.toString())));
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

  private IndexdbColumndb checkCreateConstraints(final IndexdbColumndbDTO dto) {
    // Check foreign keys
    Indexdb indexdb = getIndexdb(dto.getIndexdbId());
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    Columndb columndb = getColumndb(dto.getColumndbId());
    // Check unique keys
    checkUniqueId(indexdb, tabledb, columndb);
    checkUniqueIndexdbIdAndPosition(dto, indexdb);
    // Create entity with fks
    return IndexdbColumndb.builder()
        .id(new IndexdbColumndbKey(indexdb.getId(), tabledb.getId(), columndb.getId()))
        .indexdb(indexdb)
        .tabledb(tabledb)
        .columndb(columndb)
        .build();
  }

  private IndexdbColumndb checkUpdateConstraints(final IndexdbColumndbDTO dto, final IndexdbColumndb entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getPosition().equals(dto.getPosition())) {
      checkUniqueIndexdbIdAndPosition(dto, entity.getIndexdb());
    }
    // update entity with fks // no fks for update
    return entity;
  }

  private void checkUniqueId(final Indexdb indexdb, final Tabledb tabledb, final Columndb columndb) {
    if (indexdbColumndbRepository.existsById(new IndexdbColumndbKey(indexdb.getId(), tabledb.getId(), columndb.getId()))) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, IndexdbColumndb.class.getSimpleName())
          .addArgument(INDEXDB_ID, indexdb.getId().toString())
          .addArgument(TABLEDB_ID, tabledb.getId().toString())
          .addArgument(COLUMNDB_ID, columndb.getId().toString()));
    }
  }

  private void checkUniqueIndexdbIdAndPosition(final IndexdbColumndbDTO dto, final Indexdb indexdb) {
    if (indexdbColumndbRepository.existsByIndexdbIdAndPosition(indexdb.getId(), dto.getPosition())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument(INDEXDB_ID, indexdb.getId().toString())
          .addArgument("position", dto.getPosition().toString()));
    }
  }

  private void checkReferences(final IndexdbColumndb entity) {
    // No reference
    if (entity == null) {
      // null
    }
  }
}