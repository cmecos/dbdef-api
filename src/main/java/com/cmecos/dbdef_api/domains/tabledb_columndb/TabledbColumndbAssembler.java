package com.cmecos.dbdef_api.domains.tabledb_columndb;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * TabledbColumndb Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class TabledbColumndbAssembler extends RepresentationModelAssemblerSupport<TabledbColumndb, TabledbColumndbDTO> {

  /**
   * Constructor.
   */
  public TabledbColumndbAssembler() {
    super(TabledbColumndbController.class, TabledbColumndbDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity TabledbColumndb entity
   * @return TabledbColumndbDTO DTO object
   */
  @SuppressWarnings("null")
  @Override
  public TabledbColumndbDTO toModel(final TabledbColumndb entity) {
    return TabledbColumndbDTO.builder()
      .tabledbId(entity.getTabledb().getId())
      .columndbId(entity.getColumndb().getId())
      .position(entity.getPosition())
      .primaryKey(entity.isPrimaryKey())
      .mandatory(entity.isMandatory())
      .incremental(entity.isIncremental())
      .defaultValue(entity.getDefaultValue())
      .validValue(entity.getValidValue())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    TabledbColumndbDTO object
   * @param entity TabledbColumndb entity
   * @return TabledbColumndb entity
   */
  public TabledbColumndb toEntity(final TabledbColumndbDTO dto, final TabledbColumndb entity) {
    entity.setPosition(dto.getPosition());
    entity.setPrimaryKey(dto.isPrimaryKey());
    entity.setMandatory(dto.isMandatory());
    entity.setIncremental(dto.isIncremental());
    entity.setDefaultValue(dto.getDefaultValue());
    entity.setValidValue(dto.getValidValue());
    return entity;
  }
}
