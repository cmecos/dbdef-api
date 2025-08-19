package com.cmecos.dbdef_api.domains.columndb;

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
import com.cmecos.dbdef_api.domains.datatype.Datatype;
import com.cmecos.dbdef_api.domains.datatype.DatatypeRepository;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndb;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndbRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Columndb Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class ColumndbServiceImpl implements ColumndbService {

  private final ColumndbRepository columndbRepository;
  private final ApplicationRepository applicationRepository;
  private final DatatypeRepository datatypeRepository;
  private final TabledbColumndbRepository tabledbColumndbRepository;
  private final ColumndbAssembler columndbAssembler;
  private final PagedResourcesAssembler<Columndb> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<ColumndbDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Columndb> entities = columndbRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, columndbAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public ColumndbDTO findById(final Long id) {
    // Find entity
    Columndb entity = getColumndb(id);
    // Entity to DTO mapping
    return columndbAssembler.toModel(entity);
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
  public ColumndbDTO create(final ColumndbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Columndb entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    columndbAssembler.toEntity(dto, entity);
    // Save entity
    columndbRepository.save(entity);
    // Entity to DTO mapping
    return columndbAssembler.toModel(entity);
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
  public ColumndbDTO update(final Long id, final ColumndbDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Columndb entity = getColumndb(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity); 
    // DTO to Entity mapping
    columndbAssembler.toEntity(dto, entity);
    // Save entity
    columndbRepository.save(entity);
    // Entity to DTO mapping
    return columndbAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public ColumndbDTO delete(final Long id) {
    // Find entity
    Columndb entity = getColumndb(id);
    // Check references
    checkReferences(entity);
    // delete entity
    columndbRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return columndbAssembler.toModel(entity);
  }


  private Columndb getColumndb(final Long id) {
    return columndbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Columndb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Application getApplication(final Long id) {
    return applicationRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Application.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Datatype getDatatype(final Long id) {
    return datatypeRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Columndb checkCreateConstraints(final ColumndbDTO dto) {
    // Check foreign keys
    Application application = getApplication(dto.getApplicationId());
    Datatype datatype = getDatatype(dto.getDatatypeId());
    // Check unique keys
    checkUniqueApplicationAndCode(application, dto);
    // Create entity with fks
    return Columndb.builder()
        .application(application)
        .datatype(datatype)
        .build();
  }

  private Columndb checkUpdateConstraints(final ColumndbDTO dto, final Columndb entity) {
    // Check foreign keys
    Application application = getApplication(dto.getApplicationId());
    Datatype datatype = getDatatype(dto.getDatatypeId());
    // Check unique keys
    if (!entity.getApplication().getId().equals(dto.getApplicationId()) ||
        !entity.getCode().equals(dto.getCode())) {
      checkUniqueApplicationAndCode(application, dto);
    }
    // update entity with fks
    entity.setApplication(application);
    entity.setDatatype(datatype);
    return entity;
  }

  private void checkUniqueApplicationAndCode(final Application application, final ColumndbDTO dto) {
    if (columndbRepository.existsByApplicationAndCode(application, dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Columndb.class.getSimpleName())
          .addArgument("aplication", application.getCode())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Columndb entity) {
    // TabledbColumndb
    if (tabledbColumndbRepository.existsByColumndb(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Columndb.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, TabledbColumndb.class.getSimpleName()));
    }
  }
}
