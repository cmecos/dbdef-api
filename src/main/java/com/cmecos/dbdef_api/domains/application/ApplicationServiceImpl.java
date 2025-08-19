package com.cmecos.dbdef_api.domains.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.application.jn.JnApplicationRepository;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.columndb.ColumndbRepository;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb.TabledbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Application Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

  private final ApplicationRepository applicationRepository;
  private final JnApplicationRepository jnApplicationRepository;
  private final TabledbRepository tabledbRepository;
  private final ColumndbRepository columndbRepository;
  private final ApplicationAssembler applicationAssembler;
  private final PagedResourcesAssembler<Application> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<ApplicationDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Application> page = applicationRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(page, applicationAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public ApplicationDTO findById(final Long id) {
    // Find entity
    Application entity = getApplication(id);
    // Entity to DTO mapping
    return applicationAssembler.toModel(entity);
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
  public ApplicationDTO create(final ApplicationDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Application entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    applicationAssembler.toEntity(dto, entity);
    // Save entity
    applicationRepository.save(entity);
    // Save jn entity
    jnApplicationRepository.save(applicationAssembler.toJnEntity("I", entity));
    // Entity to DTO mapping
    return applicationAssembler.toModel(entity);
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
  public ApplicationDTO update(final Long id, final ApplicationDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Application entity = getApplication(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    applicationAssembler.toEntity(dto, entity);
    // Save entity
    applicationRepository.save(entity);
    // Save jn entity
    jnApplicationRepository.save(applicationAssembler.toJnEntity("U", entity));
    // Entity to DTO mapping
    return applicationAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public ApplicationDTO delete(final Long id) {
    // Find entity
    Application entity = getApplication(id);
    // check references
    checkReferences(entity);
    // delete entity
    applicationRepository.deleteById(entity.getId());
    // Save jn entity
    jnApplicationRepository.save(applicationAssembler.toJnEntity("D", entity));
    // Entity to DTO mapping
    return applicationAssembler.toModel(entity);
  }


  private Application getApplication(final Long id) {
    return applicationRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Application checkCreateConstraints(final ApplicationDTO dto) {
    // Check foreign keys // no fks checking for create
    // Check unique keys
    checkUniqueCode(dto);
    // Create entity with fks
    return Application.builder().build();
  }

  private Application checkUpdateConstraints(final ApplicationDTO dto, final Application entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getCode().equals(dto.getCode())) {
      checkUniqueCode(dto);
    }
    // Update entity with fks
    return entity;
  }

  private void checkUniqueCode(final ApplicationDTO dto) {
    if (applicationRepository.existsByCode(dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Application entity) {
    // tabledb
    if (tabledbRepository.existsByApplication(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, Tabledb.class.getSimpleName()));
    }
    // columndb
    if (columndbRepository.existsByApplication(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, Columndb.class.getSimpleName()));
    }
  }
}