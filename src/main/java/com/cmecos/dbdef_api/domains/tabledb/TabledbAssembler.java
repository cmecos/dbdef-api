package com.cmecos.dbdef_api.domains.tabledb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * Tabledb Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class TabledbAssembler extends RepresentationModelAssemblerSupport<Tabledb, TabledbDTO> {
  
  /**
   * Constructor.
   */
  public TabledbAssembler() {
    super(TabledbController.class, TabledbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Tabledb entity
   * @return TabledbDTO DTO object
   */
  @SuppressWarnings("null")
  @Override
  public TabledbDTO toModel(final Tabledb entity) {
    return TabledbDTO.builder()
      .id(entity.getId())
      .applicationId(entity.getApplication().getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .journal(entity.isJournal())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto TabledbDTO object
   * @param entity Tabledb entity
   * @return Tabledb entity
   */
  public Tabledb toEntity(final TabledbDTO dto, final Tabledb entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    entity.setJournal(dto.isJournal());
    return entity;
  }
}
