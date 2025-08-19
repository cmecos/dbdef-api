package com.cmecos.dbdef_api.domains.datatype;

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
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatype;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatypeRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Datatype Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class DatatypeServiceImpl implements DatatypeService {

  private final DatatypeRepository datatypeRepository;
  private final ColumndbRepository columndbRepository;
  private final LanguageDatatypeRepository languageDatatypeRepository;
  private final DatatypeAssembler datatypeAssembler;
  private final PagedResourcesAssembler<Datatype> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<DatatypeDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Datatype> entities = datatypeRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, datatypeAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public DatatypeDTO findById(final Long id) {
    // Find entity
    Datatype entity = getDatatype(id);
    // Entity to DTO mapping
    return datatypeAssembler.toModel(entity);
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
  public DatatypeDTO create(final DatatypeDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Datatype entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    datatypeAssembler.toEntity(dto, entity);
    // Save entity
    datatypeRepository.save(entity);
    // Entity to DTO mapping
    return datatypeAssembler.toModel(entity);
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
  public DatatypeDTO update(final Long id, final DatatypeDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Datatype entity = getDatatype(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    datatypeAssembler.toEntity(dto, entity);
    // Save entity
    datatypeRepository.save(entity);
    // Entity to DTO mapping
    return datatypeAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public DatatypeDTO delete(final Long id) {
    // Find entity
    Datatype entity = getDatatype(id);
    // Check references
    checkReferences(entity);
    // delete entity
    datatypeRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return datatypeAssembler.toModel(entity);
  }



  private Datatype getDatatype(final Long id) {
    return datatypeRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Datatype checkCreateConstraints(final DatatypeDTO dto) {
    // Check foreign keys // no fks checking for create
    // Check unique keys
    checkUniqueCode(dto);
    // Create entity with fks
    return Datatype.builder().build();
  }

  private Datatype checkUpdateConstraints(final DatatypeDTO dto, final Datatype entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getCode().equals(dto.getCode())) {
      checkUniqueCode(dto);
    }
    // Update entity with fks
    return entity;
  }

  private void checkUniqueCode(final DatatypeDTO dto) {
    if (datatypeRepository.existsByCode(dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Datatype entity) {
    // columndb
    if (columndbRepository.existsByDatatype(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, Columndb.class.getSimpleName()));
    }
    // LanguageDatatype
    if (languageDatatypeRepository.existsByDatatype(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, LanguageDatatype.class.getSimpleName()));
    }
  }
}