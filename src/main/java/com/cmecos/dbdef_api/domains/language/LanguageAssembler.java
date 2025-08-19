package com.cmecos.dbdef_api.domains.language;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * Language Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class LanguageAssembler extends RepresentationModelAssemblerSupport<Language, LanguageDTO> {

  /**
   * Constructor.
   */
  public LanguageAssembler() {
    super(LanguageController.class, LanguageDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Language entity
   * @return LanguageDTO
   */
  @SuppressWarnings("null")
  @Override
  public LanguageDTO toModel(final Language entity) {
    return LanguageDTO.builder()
      .id(entity.getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto LanguageDTO
   * @param entity Language entity
   * @return Language entity
   */
  public Language toEntity(final LanguageDTO dto, final Language entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    return entity;
  }
}
