package com.cmecos.dbdef_api.domains.indexdb_columndb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * IndexdbColumndb Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class IndexdbColumndbAssembler extends RepresentationModelAssemblerSupport<IndexdbColumndb, IndexdbColumndbDTO> {

  /**
   * Constructor.
   */
  public IndexdbColumndbAssembler() {
    super(IndexdbColumndbController.class, IndexdbColumndbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity IndexdbColumndb entity
   * @return IndexdbColumndbDTO DTO object
   */
  @SuppressWarnings("null")
  @Override
  public IndexdbColumndbDTO toModel(final IndexdbColumndb entity) {
    return IndexdbColumndbDTO.builder()
      .indexdbId(entity.getIndexdb().getId())
      .tabledbId(entity.getTabledb().getId())
      .columndbId(entity.getColumndb().getId())
      .position(entity.getPosition())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    IndexdbColumndbDTO
   * @param entity IndexdbColumndb entity
   * @return IndexdbColumndb entity
   */
  public IndexdbColumndb toEntity(final IndexdbColumndbDTO dto, final IndexdbColumndb entity) {
    entity.setPosition(dto.getPosition());
    return entity;
  }
}
