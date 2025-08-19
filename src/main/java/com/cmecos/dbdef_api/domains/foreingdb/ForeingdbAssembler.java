package com.cmecos.dbdef_api.domains.foreingdb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * IndexdbAssembler class.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class ForeingdbAssembler extends RepresentationModelAssemblerSupport<Foreingdb, ForeingdbDTO> {

  /**
   * Constructor.
   */
  public ForeingdbAssembler() {
    super(ForeingdbController.class, ForeingdbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Foreingdb entity
   * @return ForeingdbDTO
   */
  @SuppressWarnings("null")
  @Override
  public ForeingdbDTO toModel(final Foreingdb entity) {
    return ForeingdbDTO.builder()
        .id(entity.getId())
        .tabledbId(entity.getTabledb().getId())
        .fkTabledbId(entity.getFkTabledb().getId())
        .code(entity.getCode())
        .description(entity.getDescription())
        .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    ForeingdbDTO
   * @param entity Foreingdb entity
   * @return Foreingdb entity
   */
  public Foreingdb toEntity(final ForeingdbDTO dto, final Foreingdb entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    return entity;
  }
}
  