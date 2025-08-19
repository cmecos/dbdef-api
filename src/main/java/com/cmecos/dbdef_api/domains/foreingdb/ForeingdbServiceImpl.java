package com.cmecos.dbdef_api.domains.foreingdb;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.foreingdb_columndb.ForeingdbColumndb;
import com.cmecos.dbdef_api.domains.foreingdb_columndb.ForeingdbColumndbRepository;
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
public class ForeingdbServiceImpl implements ForeingdbService {

  private final ForeingdbRepository foreingdbRepository;
  private final TabledbRepository tabledbRepository;
  private final ForeingdbColumndbRepository foreingdbColumndbRepository;
  private final ForeingdbAssembler foreingdbAssembler;
  private final PagedResourcesAssembler<Foreingdb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param applicationId application id.
   * @param pageable      pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<ForeingdbDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Foreingdb> entities = foreingdbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, foreingdbAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public ForeingdbDTO findById(final Long id) {
    // Find entity
    Foreingdb entity = getForeingdb(id);
    // Entity to DTO mapping
    return foreingdbAssembler.toModel(entity);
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
  public ForeingdbDTO create(final ForeingdbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Foreingdb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    foreingdbAssembler.toEntity(dto, entity);
    // Save entity
    foreingdbRepository.save(entity);
    // Entity to DTO mapping
    return foreingdbAssembler.toModel(entity);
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
  public ForeingdbDTO update(final Long id, final ForeingdbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Foreingdb entity = getForeingdb(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    foreingdbAssembler.toEntity(dto, entity);
    // Save entity
    foreingdbRepository.save(entity);
    // Entity to DTO mapping
    return foreingdbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public ForeingdbDTO delete(final Long id) {
    // Find entity
    Foreingdb entity = getForeingdb(id);
    // Check references
    checkReferences(entity);
    // delete entity
    foreingdbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return foreingdbAssembler.toModel(entity);
  }

  private Foreingdb getForeingdb(final Long id) {
    return foreingdbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Foreingdb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Foreingdb checkCreateConstraints(final ForeingdbDTO dto) {
    // Check foreign keys
    Tabledb tabledb = getTabledb(dto.getTabledbId());
    Tabledb fkTabledb = getTabledb(dto.getFkTabledbId());
    // Check unique keys
    checkUniqueTabledbIdAndCode(tabledb, dto);
    // Create entity with fks
    return Foreingdb.builder()
        .tabledb(tabledb)
        .fkTabledb(fkTabledb)
        .build();
  }

  private Foreingdb checkUpdateConstraints(final ForeingdbDTO dto, final Foreingdb entity) {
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

  private void checkUniqueTabledbIdAndCode(final Tabledb tabledb, final ForeingdbDTO dto) {
    if (foreingdbRepository.existsByTabledbIdAndCode(tabledb.getId(), dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Foreingdb.class.getSimpleName())
          .addArgument("tabledbId", tabledb.getId().toString())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Foreingdb entity) {
    // indexdbColumndb
    if (foreingdbColumndbRepository.existsByForeingdb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Foreingdb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, ForeingdbColumndb.class.getSimpleName()));
    }
  }
}
