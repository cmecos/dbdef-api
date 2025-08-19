package com.cmecos.dbdef_api.domains.language;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatype;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatypeRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Language Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class LanguageServiceImpl implements LanguageService {
  
  private final LanguageRepository languageRepository;
  private final LanguageDatatypeRepository languageDatatypeRepository;
  private final LanguageAssembler languageAssembler;
  private final PagedResourcesAssembler<Language> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<LanguageDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<Language> page = languageRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(page, languageAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public LanguageDTO findById(final Long id) {
    // Find entity
    Language entity = getLanguage(id);
    // Entity to DTO mapping
    return languageAssembler.toModel(entity);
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
  public LanguageDTO create(final LanguageDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    Language entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    languageAssembler.toEntity(dto, entity);
    // Save entity
    languageRepository.save(entity);
    // Entity to DTO mapping
    return languageAssembler.toModel(entity);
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
  public LanguageDTO update(final Long id, final LanguageDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    Language entity = getLanguage(id);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    languageAssembler.toEntity(dto, entity);
    // Save entity
    languageRepository.save(entity);
    // Entity to DTO mapping
    return languageAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public LanguageDTO delete(final Long id) {
    // Find entity
    Language entity = getLanguage(id);
    // check references
    checkReferences(entity);
    // delete entity
    languageRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return languageAssembler.toModel(entity);
  }


  private Language getLanguage(final Long id) {
    return languageRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Language.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Language checkCreateConstraints(final LanguageDTO dto) {
    // Check foreign keys // no fks checking for create
    // Check unique keys
    checkUniqueCode(dto);
    // Create entity with fks
    return Language.builder().build();
  }

  private Language checkUpdateConstraints(final LanguageDTO dto, final Language entity) {
    // Check foreign keys // no fks checking for update
    // Check unique keys
    if (!entity.getCode().equals(dto.getCode())) {
      checkUniqueCode(dto);
    }
    // Update entity with fks
    return entity;
  }

  private void checkUniqueCode(final LanguageDTO dto) {
    if (languageRepository.existsByCode(dto.getCode())) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, Language.class.getSimpleName())
          .addArgument("code", dto.getCode()));
    }
  }

  private void checkReferences(final Language entity) {
    // LanguageDatatype
    if (languageDatatypeRepository.existsByLanguage(entity)) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.REFERENCE)
          .addArgument(MsgConst.ENTITY, Language.class.getSimpleName())
          .addArgument("id", entity.getId().toString())
          .addArgument("code", entity.getCode())
          .addArgument(MsgConst.ENTITY_REF, LanguageDatatype.class.getSimpleName()));
    }
  }
}