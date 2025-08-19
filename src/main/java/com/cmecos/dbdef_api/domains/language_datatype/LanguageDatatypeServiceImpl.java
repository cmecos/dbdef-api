package com.cmecos.dbdef_api.domains.language_datatype;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.datatype.Datatype;
import com.cmecos.dbdef_api.domains.datatype.DatatypeRepository;
import com.cmecos.dbdef_api.domains.language.Language;
import com.cmecos.dbdef_api.domains.language.LanguageRepository;
import com.cmecos.dbdef_api.exceptions.BadRequestServiceException;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * LanguageDatatype Service implementation.
 * 
 * @author    CMS.
 * @version   0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class LanguageDatatypeServiceImpl implements LanguageDatatypeService {
  
  private final LanguageDatatypeRepository languageDatatypeRepository;
  private final LanguageRepository languageRepository;
  private final DatatypeRepository datatypeRepository;
  private final LanguageDatatypeAssembler languageDatatypeAssembler;
  private final PagedResourcesAssembler<LanguageDatatype> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<LanguageDatatypeDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<LanguageDatatype> entities = languageDatatypeRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(entities, languageDatatypeAssembler);
  }

  /**
   * find by id.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public LanguageDatatypeDTO findById(final Long languageId, final Long datatypeId) {
    // Find entity
    LanguageDatatype entity = getLanguageDatatype(languageId, datatypeId);
    // Entity to DTO mapping
    return languageDatatypeAssembler.toModel(entity);
  }

  /**
   * create.
   * 
   * @param dto DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  @Override
  @Transactional
  public LanguageDatatypeDTO create(final LanguageDatatypeDTO dto, final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Check constraints and create entity with fks
    LanguageDatatype entity = checkCreateConstraints(dto);
    // DTO to Entity mapping
    languageDatatypeAssembler.toEntity(dto, entity);
    // Save entity
    languageDatatypeRepository.save(entity);
    // Entity to DTO mapping
    return languageDatatypeAssembler.toModel(entity);
  }

  /**
   * update.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  @Override
  @Transactional
  public LanguageDatatypeDTO update(
      final Long languageId, 
      final Long datatypeId,
      final LanguageDatatypeDTO dto, 
      final BindingResult result) {
    // DTO validation
    dto.validateInputFormat(result);
    // Find entity
    LanguageDatatype entity = getLanguageDatatype(languageId, datatypeId);
    // Check constraints and update entity with fks
    checkUpdateConstraints(dto, entity);
    // DTO to Entity mapping
    languageDatatypeAssembler.toEntity(dto, entity);
    // Save entity
    languageDatatypeRepository.save(entity);
    // Entity to DTO mapping
    return languageDatatypeAssembler.toModel(entity);
  }

  /**
   * delete.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return DTO of the deleted entity.
   */
  @Override
  @Transactional
  public LanguageDatatypeDTO delete(final Long languageId, final Long datatypeId) {
    // Find entity
    LanguageDatatype entity = getLanguageDatatype(languageId, datatypeId);
    // Check reference
    checkReferences(entity);
    // delete entity
    languageDatatypeRepository.deleteById(entity.getId());
    // Entity to DTO mapping
    return languageDatatypeAssembler.toModel(entity);
  }


  private LanguageDatatype getLanguageDatatype(final Long languageId, final Long datatypeId) {
    return languageDatatypeRepository.findById(languageId, datatypeId).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
            .addArgument("languageId", languageId.toString())
            .addArgument("datatypeId", datatypeId.toString()))
    );
  }

  private Language getLanguage(final Long id) {
    return languageRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Language.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Datatype getDatatype(final Long id) {
    return datatypeRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Datatype.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private LanguageDatatype checkCreateConstraints(final LanguageDatatypeDTO dto) {
    // Check foreign keys
    Language language = getLanguage(dto.getLanguageId());
    Datatype datatype = getDatatype(dto.getDatatypeId());
    // Check unique keys
    checkUniqueId(language, datatype);
    // Create entity with fks
    return LanguageDatatype.builder()
        .id(new LanguageDatatypeKey(language.getId(), datatype.getId()))
        .language(language)
        .datatype(datatype)
        .build();
  }

  private LanguageDatatype checkUpdateConstraints(final LanguageDatatypeDTO dto, final LanguageDatatype entity) {
    // Check foreign keys     // no fks checking for update
    // Check unique keys      // no uks checking for update
    // update entity with fks // no fks for update
    // code to avoid warnings
    if (dto == null && entity == null) {
      // null
    }
    return entity;
  }

  private void checkUniqueId(final Language language, final Datatype datatype) {
    if (languageDatatypeRepository.existsById(new LanguageDatatypeKey(language.getId(), datatype.getId()))) {
      throw new BadRequestServiceException(Advice.error("400", ErrConst.UNIQUE)
          .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
          .addArgument("language", language.getCode())
          .addArgument("datatype", datatype.getCode()));
    }
  }

  private void checkReferences(final LanguageDatatype entity) {
    // No references, code to avoid warnings
    if (entity == null) {
      // null
    }
  }
}