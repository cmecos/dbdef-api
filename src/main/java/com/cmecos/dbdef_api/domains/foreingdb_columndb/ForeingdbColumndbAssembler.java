package com.cmecos.dbdef_api.domains.foreingdb_columndb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * IndexdbColumndb Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class ForeingdbColumndbAssembler extends RepresentationModelAssemblerSupport<ForeingdbColumndb, ForeingdbColumndbDTO> {

  /**
   * Constructor.
   */
  public ForeingdbColumndbAssembler() {
    super(ForeingdbColumndbController.class, ForeingdbColumndbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity ForeingdbColumndb entity
   * @return ForeingdbColumndb DTO object
   */
  @SuppressWarnings("null")
  @Override
  public ForeingdbColumndbDTO toModel(final ForeingdbColumndb entity) {
    return ForeingdbColumndbDTO.builder()
        .foreingdbId(entity.getForeingdb().getId())
        .tabledbId(entity.getTabledb().getId())
        .columndbId(entity.getColumndb().getId())
        .position(entity.getPosition())
        .fkTabledbId(entity.getFkTabledb().getId())
        .fkColumndbId(entity.getFkColumndb().getId())
        .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    ForeingdbColumndbDTO
   * @param entity ForeingdbColumndb entity
   * @return ForeingdbColumndb entity
   */
  public ForeingdbColumndb toEntity(final ForeingdbColumndbDTO dto, final ForeingdbColumndb entity) {
    entity.setPosition(dto.getPosition());
    return entity;
  }
}
