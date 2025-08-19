package com.cmecos.dbdef_api.domains.tabledb;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.application.Application;
import com.cmecos.dbdef_api.domains.application.ApplicationRepository;
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.foreingdb.ForeingdbRepository;
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.indexdb.IndexdbRepository;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndb;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Tabledb Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class TabledbServiceImpl implements TabledbService {

  private final TabledbRepository tabledbRepository;
  private final ApplicationRepository applicationRepository;
  private final TabledbColumndbRepository tabledbColumndbRepository;
  private final ForeingdbRepository foreingdbRepository;
  private final IndexdbRepository indexdbRepository;
  private final TabledbAssembler tabledbAssembler;
  private final PagedResourcesAssembler<Tabledb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<TabledbDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Tabledb> entities = tabledbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, tabledbAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public TabledbDTO findById(final Long id) {
    // Find entity
    Tabledb entity = getTabledb(id);
    // Entity to DTO mapping
    return tabledbAssembler.toModel(entity);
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
  public TabledbDTO create(final TabledbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Tabledb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    tabledbAssembler.toEntity(dto, entity);
    // Save entity
    tabledbRepository.save(entity);
    // Entity to DTO mapping
    return tabledbAssembler.toModel(entity);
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
  public TabledbDTO update(final Long id, final TabledbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Tabledb entity = getTabledb(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    tabledbAssembler.toEntity(dto, entity);
    // Save entity
    tabledbRepository.save(entity);
    // Entity to DTO mapping
    return tabledbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id  entity id.
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public TabledbDTO delete(final Long id) {
    // Find entity
    Tabledb entity = getTabledb(id);
    // Check references
    checkReferences(entity);
    // delete entity
    tabledbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return tabledbAssembler.toModel(entity);
  }


  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Application getApplication(final Long id) {
    return applicationRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Tabledb checkCreateConstraints(final TabledbDTO dto) {
    // Check foreign keys
    Application application = getApplication(dto.getApplicationId());
    // Check unique keys
    checkUniqueApplicationAndCode(application, dto);
    // Create entity with fks
    return Tabledb.builder()
        .application(application)
        .build();
  }

  private Tabledb checkUpdateConstraints(final TabledbDTO dto, final Tabledb entity) {
    // Check foreign keys
    Application application = getApplication(dto.getApplicationId());
    // Check unique keys
    if (!entity.getApplication().getId().equals(dto.getApplicationId()) || 
        !entity.getCode().equals(dto.getCode())) {
      checkUniqueApplicationAndCode(application, dto);
    }
    // Update entity with fks
    entity.setApplication(application);
    return entity;
  }

  private void checkUniqueApplicationAndCode(final Application application, final TabledbDTO dto) {
    if (tabledbRepository.existsByApplicationAndCode(application, dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument("aplication", application.getCode())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Tabledb entity) {
    // tabledbColumndb
    if (tabledbColumndbRepository.existsByTabledb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, TabledbColumndb.class.getSimpleName()));
    }

    // foreingdb
    if (foreingdbRepository.existsByTabledb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, Foreingdb.class.getSimpleName()));
    }

    // indexdb
    if (indexdbRepository.existsByTabledb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, Indexdb.class.getSimpleName()));
    }
  }
}
