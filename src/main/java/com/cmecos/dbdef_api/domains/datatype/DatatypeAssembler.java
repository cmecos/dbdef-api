package com.cmecos.dbdef_api.domains.datatype;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

/**
 * Datatype Assembler.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class DatatypeAssembler extends RepresentationModelAssemblerSupport<Datatype, DatatypeDTO> {
  
  /**
   * Constructor.
   */
  public DatatypeAssembler() {
    super(DatatypeController.class, DatatypeDTO.class);
  }

  /**
   * Convert entity to DTO.
   * 
   * @param entity Datatype entity
   * @return Datatype DTO
   */
  @SuppressWarnings("null")
  @Override
  public DatatypeDTO toModel(final Datatype entity) {
    return DatatypeDTO.builder()
      .id(entity.getId())
      .code(entity.getCode())
      .description(entity.getDescription())
      .prefix(entity.getPrefix())
      .dataLength(entity.getDataLength())
      .build();
  }

  /**
   * Convert DTO to entity.
   * 
   * @param dto    Datatype DTO
   * @param entity Datatype entity
   * @return Datatype entity
   */
  public Datatype toEntity(final DatatypeDTO dto, final Datatype entity) {
    entity.setCode(dto.getCode());
    entity.setDescription(dto.getDescription());
    entity.setPrefix(dto.getPrefix());
    entity.setDataLength(dto.getDataLength());
    return entity;
  }
}
