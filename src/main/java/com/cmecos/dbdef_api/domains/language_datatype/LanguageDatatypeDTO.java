package com.cmecos.dbdef_api.domains.language_datatype;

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
 * LanguageDatatype DTO.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Schema(name = "LanguageDatatype", title = "LanguageDatatype", description = "Source code definition by data Type")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Builder
public class LanguageDatatypeDTO extends RepresentationModel<LanguageDatatypeDTO> implements DtoValidation {

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long languageId;

  @NotNull(message = ErrConst.NOT_BLANK, groups = { CheckFirst.class })
  private Long datatypeId;

  @NotBlank(message = ErrConst.NOT_BLANK, groups = {CheckFirst.class})
  @Size(min = 1, max = 64, groups= {CheckSecond.class})
  @Pattern(regexp = RegexConst.ALPHANUMERIC, message = ErrConst.ALPHANUMERIC, groups = { CheckThird.class })
  private String type;

  @Schema(hidden = true)
  public void setLinks(final Link... links) {
    super.add(links);
  }
}