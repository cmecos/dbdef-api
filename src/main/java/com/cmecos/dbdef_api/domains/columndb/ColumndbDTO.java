package com.cmecos.dbdef_api.domains.columndb;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.RegexConst;
import com.cmecos.dbdef_api.validation.CheckFirst;
import com.cmecos.dbdef_api.validation.CheckSecond;
import com.cmecos.dbdef_api.validation.CheckThird;
import com.cmecos.dbdef_api.validation.DtoValidation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Columndb model.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "Columndb", title = "Columndb", description = "Column definition")
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColumndbDTO extends RepresentationModel<ColumndbDTO> implements DtoValidation {

  private Long id;
  
  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long applicationId;

  @NotBlank(message = ErrConst.NOT_BLANK, groups = {CheckFirst.class})
  @Size(min = 1, max = 64, groups= {CheckSecond.class})
  @Pattern(regexp = RegexConst.CODE, message = ErrConst.CODE, groups = {CheckThird.class })
  private String code;

  @NotBlank(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  @Size(min = 1, max = 256, groups = { CheckSecond.class })
  private String description;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long datatypeId;

  @Min(value = 1, groups = { CheckFirst.class })
  @Max(value = 999999, groups = {CheckSecond.class })
  private Integer dataLength;

  @Min(value = 1, groups = { CheckFirst.class })
  @Max(value = 99, groups = { CheckSecond.class })
  private Integer dataPrecision;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean mandatory;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean incremental;

  @Size(min = 0, max = 256)
  private String defaultValue;

  @Size(min = 0, max = 256)
  private String validValue;
  
  @Min(value = 1, groups = { CheckFirst.class })
  @Max(value = 999, groups = { CheckSecond.class })
  private Integer position;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}