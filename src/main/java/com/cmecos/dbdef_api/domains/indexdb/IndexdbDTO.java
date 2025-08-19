package com.cmecos.dbdef_api.domains.indexdb;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.RegexConst;
import com.cmecos.dbdef_api.validation.CheckFirst;
import com.cmecos.dbdef_api.validation.CheckSecond;
import com.cmecos.dbdef_api.validation.CheckThird;
import com.cmecos.dbdef_api.validation.DtoValidation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * IndexdbDTO model.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "Indexdb", title = "Indexdb", description = "Index definition")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Builder
public class IndexdbDTO extends RepresentationModel<IndexdbDTO> implements DtoValidation {

  private Long id;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long tabledbId;
  
  @NotBlank(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  @Size(min = 1, max = 64, groups = { CheckSecond.class })
  @Pattern(regexp = RegexConst.CODE, message = ErrConst.CODE, groups = { CheckThird.class })
  private String code;

  @NotBlank(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  @Size(min = 1, max = 256, groups = { CheckSecond.class })
  private String description;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean uniqueIndex;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}