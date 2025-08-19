package com.cmecos.dbdef_api.domains.columndb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * Columndb Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class ColumndbAssembler extends RepresentationModelAssemblerSupport<Columndb, ColumndbDTO> {

  /**
   * Constructor.
   */
  public ColumndbAssembler() {
    super(ColumndbController.class, ColumndbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Columndb entity
   * @return ColumndbDTO
   */
  @SuppressWarnings("null")
  @Override
  public ColumndbDTO toModel(final Columndb entity) {
    return ColumndbDTO.builder()
      .id(entity.getId())
      .applicationId(entity.getApplication().getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .datatypeId(entity.getDatatype().getId())
      .dataLength(entity.getDataLength())
      .dataPrecision(entity.getDataPrecision())
      .mandatory(entity.isMandatory())
      .incremental(entity.isIncremental())
      .defaultValue(entity.getDefaultValue())
      .validValue(entity.getValidValue())
      .position(entity.getPosition())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    ColumndbDTO
   * @param entity Columndb entity
   * @return Columndb entity
   */
  public Columndb toEntity(final ColumndbDTO dto, final Columndb entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    entity.setDataLength(dto.getDataLength());
    entity.setDataPrecision(dto.getDataPrecision());
    entity.setMandatory(dto.isMandatory());
    entity.setIncremental(dto.isIncremental());
    entity.setDefaultValue(dto.getDefaultValue());
    entity.setValidValue(dto.getValidValue());
    entity.setPosition(dto.getPosition());
    return entity;
  }
}
