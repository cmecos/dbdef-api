package com.cmecos.dbdef_api.domains.indexdb;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndb;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndbRepository;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb.TabledbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Indexdb Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class IndexdbServiceImpl implements IndexdbService {

  private final IndexdbRepository indexdbRepository;
  private final TabledbRepository tabledbRepository;
  private final IndexdbColumndbRepository indexdbColumndbRepository;
  private final IndexdbAssembler indexdbAssembler;
  private final PagedResourcesAssembler<Indexdb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<IndexdbDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Indexdb> entities = indexdbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, indexdbAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public IndexdbDTO findById(final Long id) {
    // Find entity
    Indexdb entity = getIndexdb(id);
    // Entity to DTO mapping
    return indexdbAssembler.toModel(entity);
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
  public IndexdbDTO create(final IndexdbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Indexdb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    indexdbAssembler.toEntity(dto, entity);
    // Save entity
    indexdbRepository.save(entity);
    // Entity to DTO mapping
    return indexdbAssembler.toModel(entity);
  }

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  @Override
  @Transactional
  public IndexdbDTO update(final Long id, final IndexdbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Indexdb entity = getIndexdb(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    indexdbAssembler.toEntity(dto, entity);
    // Save entity
    indexdbRepository.save(entity);
    // Entity to DTO mapping
    return indexdbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public IndexdbDTO delete(final Long id) {
    // Find entity
    Indexdb entity = getIndexdb(id);
    // Check references
    checkReferences(entity);
    // delete entity
    indexdbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return indexdbAssembler.toModel(entity);
  }


  private Indexdb getIndexdb(final Long id) {
    return indexdbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Indexdb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Indexdb checkCreateConstraints(final IndexdbDTO dto) {
    // Check foreign keys
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    // Check unique keys
    checkUniqueTabledbIdAndCode(tabledb, dto);
    // Create entity with fks
    return Indexdb.builder()
        .tabledb(tabledb)
        .build();
  }

  private Indexdb checkUpdateConstraints(final IndexdbDTO dto, final Indexdb entity) {
    // Check foreign keys
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    // Check unique keys
    if (!entity.getCode().equals(dto.getCode())) {
      checkUniqueTabledbIdAndCode(tabledb, dto);
    }
    // update entity with fks
    entity.setTabledb(tabledb);
    return entity;
  }

  private void checkUniqueTabledbIdAndCode(final Tabledb tabledb, final IndexdbDTO dto) {
    if (indexdbRepository.existsByTabledbIdAndCode(tabledb.getId(), dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Foreingdb.class.getSimpleName())
          .addArgument("tabledbId", tabledb.getId().toString())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Indexdb entity) {
    // indexdbColumndb
    if (indexdbColumndbRepository.existsByIndexdb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Indexdb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, IndexdbColumndb.class.getSimpleName()));
    }
  }
}
