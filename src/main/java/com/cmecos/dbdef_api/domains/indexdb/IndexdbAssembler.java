package com.cmecos.dbdef_api.domains.indexdb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * IndexdbAssembler class.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class IndexdbAssembler extends RepresentationModelAssemblerSupport<Indexdb, IndexdbDTO> {

  /**
   * Constructor.
   */
  public IndexdbAssembler() {
    super(IndexdbController.class, IndexdbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Indexdb entity
   * @return IndexdbDTO
   */
  @SuppressWarnings("null")
  @Override
  public IndexdbDTO toModel(final Indexdb entity) {
    return IndexdbDTO.builder()
      .id(entity.getId())
      .tabledbId(entity.getTabledb().getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .uniqueIndex(entity.isUniqueIndex())  
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto IndexdbDTO
   * @param entity Indexdb entity
   * @return Indexdb entity
   */
  public Indexdb toEntity(final IndexdbDTO dto, final Indexdb entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    entity.setUniqueIndex(dto.isUniqueIndex());
    return entity;
  }
}
