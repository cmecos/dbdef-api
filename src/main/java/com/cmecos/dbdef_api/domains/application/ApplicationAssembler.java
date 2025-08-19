package com.cmecos.dbdef_api.domains.application;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.domains.application.jn.JnApplication;

/**
 * Application Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class ApplicationAssembler extends RepresentationModelAssemblerSupport<Application, ApplicationDTO> {

  /**
   * Constructor.
   */
  public ApplicationAssembler() {
    super(ApplicationController.class, ApplicationDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Application entity
   * @return ApplicationDTO
   */
  @SuppressWarnings("null")
  @Override
  public ApplicationDTO toModel(final Application entity) {
    return ApplicationDTO.builder()
      .id(entity.getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    ApplicationDTO
   * @param entity Application entity
   * @return Application entity
   */
  public Application toEntity(final ApplicationDTO dto, final Application entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    return entity;
  }

  /**
   * Convert entity to Journal entity.
   * 
   * @param operation String
   * @param entity    Application entity
   * @return Journal entity
   */
  public JnApplication toJnEntity(final String operation, final Application entity) {
    return JnApplication.builder()
        .jnOperation(operation)
        .jnTimestamp(entity.getUpdatedAt())
        .jnUser(entity.getUpdatedBy())
        .id(entity.getId())
        .code(entity.getCode())
        .description(entity.getDescription())
        .createdAt(entity.getCreatedAt())
        .updatedAt(entity.getUpdatedAt())
        .createdBy(entity.getCreatedBy())
        .updatedBy(entity.getUpdatedBy())
        .enabled(entity.isEnabled())
        .build();
  }
}