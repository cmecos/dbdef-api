package com.cmecos.dbdef_api.domains.application.jn;

import java.time.format.DateTimeFormatter;

import org.springframework.core.env.Environment;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.constants.AppConst;

/**
 * JnApplication Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class JnApplicationAssembler extends RepresentationModelAssemblerSupport<JnApplication, JnApplicationDTO> {

  private Environment environment;

  /**
   * Constructor.
   */
  public JnApplicationAssembler(Environment environment) {
    super(JnApplicationController.class, JnApplicationDTO.class);
    this.environment = environment;
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity JnApplication entity
   * @return JnApplicationDTO
   */
  @SuppressWarnings("null")
  @Override
  public JnApplicationDTO toModel(final JnApplication entity) {
    return JnApplicationDTO.builder()
        .jnId(entity.getJnId())
        .jnOperation(entity.getJnOperation())
        .jnTimestamp(entity.getJnTimestamp().format(DateTimeFormatter.ofPattern(environment.getProperty(AppConst.DATETIME_FORMAT))))
        .jnUser(entity.getJnUser())
        .id(entity.getId())
        .code(entity.getCode())
        .description(entity.getDescription())
        .createdAt(entity.getCreatedAt().format(DateTimeFormatter.ofPattern(environment.getProperty(AppConst.DATETIME_FORMAT))))
        .updatedAt(entity.getUpdatedAt().format(DateTimeFormatter.ofPattern(environment.getProperty(AppConst.DATETIME_FORMAT))))
        .createdBy(entity.getCreatedBy())
        .updatedBy(entity.getUpdatedBy())
        .enabled(entity.isEnabled())
        .build(); 
  }
}