package com.cmecos.dbdef_api.domains.foreingdb_columndb;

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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * ForeingdbColumndb DTO.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "ForeingdbColumndb", title = "ForeingdbColumndb", description = "Foreing keys definition by Table/Column")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Builder
public class ForeingdbColumndbDTO extends RepresentationModel<ForeingdbColumndbDTO> implements DtoValidation {

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long foreingdbId;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long tabledbId;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long columndbId;

  @NotNull(groups = { CheckFirst.class })
  @Min(value = 1, groups = { CheckSecond.class })
  @Max(value = 999, groups = { CheckThird.class })
  private Integer position;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long fkTabledbId;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long fkColumndbId;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}