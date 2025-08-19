package com.cmecos.dbdef_api.domains.tabledb_columndb;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.validation.CheckFirst;
import com.cmecos.dbdef_api.validation.CheckSecond;
import com.cmecos.dbdef_api.validation.CheckThird;
import com.cmecos.dbdef_api.validation.DtoValidation;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * TabledbColumndb DTO.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "TabledbColumndb", title = "TabledbColumndb", description = "Column definition by table")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Builder
public class TabledbColumndbDTO extends RepresentationModel<TabledbColumndbDTO> implements DtoValidation {
  
  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long tabledbId;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long columndbId;

  @NotNull(groups = { CheckFirst.class })
  @Min(value = 1, groups = { CheckSecond.class })
  @Max(value = 999, groups = {CheckThird.class })
  private Integer position;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean primaryKey;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean mandatory;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private boolean incremental;

  @Size(min = 0, max = 256)
  private String defaultValue;

  @Size(min = 0, max = 256)
  private String validValue;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}
