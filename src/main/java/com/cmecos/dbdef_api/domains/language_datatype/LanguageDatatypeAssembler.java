package com.cmecos.dbdef_api.domains.language_datatype;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * LanguageDatatype Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class LanguageDatatypeAssembler extends RepresentationModelAssemblerSupport<LanguageDatatype, LanguageDatatypeDTO> {
  
  /**
   * Constructor.
   */
  public LanguageDatatypeAssembler() {
    super(LanguageDatatypeController.class, LanguageDatatypeDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity LanguageDatatype entity
   * @return LanguageDatatypeDTO DTO
   */
  @SuppressWarnings("null")
  @Override
  public LanguageDatatypeDTO toModel(final LanguageDatatype entity) {
    return LanguageDatatypeDTO.builder()
      .languageId(entity.getLanguage().getId())
      .datatypeId(entity.getDatatype().getId())
      .type(entity.getType())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    LanguageDatatypeDTO
   * @param entity LanguageDatatype entity
   * @return LanguageDatatype entity
   */
  public LanguageDatatype toEntity(final LanguageDatatypeDTO dto, final LanguageDatatype entity) {
    entity.setType(dto.getType());
    return entity;
  }
}
