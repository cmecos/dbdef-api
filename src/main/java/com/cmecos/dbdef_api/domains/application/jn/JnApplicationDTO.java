package com.cmecos.dbdef_api.domains.application.jn;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * JnApplication DTO.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "JnApplication", title = "JnApplication", description = "Journal Application definition")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Builder
public class JnApplicationDTO extends RepresentationModel<JnApplicationDTO> {

  private Long jnId;
  private String jnOperation;
  private String jnTimestamp;
  private String jnUser;

  private Long id;
  private String code;
  private String description;

  private String createdAt;
  private String updatedAt;
  private String createdBy;
  private String updatedBy;
  private boolean enabled;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}