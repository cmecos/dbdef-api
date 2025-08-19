package com.cmecos.dbdef_api.domains.language_datatype;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cmecos.dbdef_api.validation.OrderedChecks;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * LanguageDatatype Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "LanguageDatatype", description = "LanguageDatatype management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class LanguageDatatypeController {

  private final LanguageDatatypeService languageDatatypeService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all languageDatatype objects")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = LanguageDatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/language-datatypes")
  public ResponseEntity<PagedModel<LanguageDatatypeDTO>> findAll(
      @ParameterObject @PageableDefault(sort = {"language.code", "datatype.code"}) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(languageDatatypeService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a languageDatatype object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = LanguageDatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/language-datatypes/{language-id}/{datatype-id}")
  public ResponseEntity<LanguageDatatypeDTO> findById(
      @Parameter(description = "Id of language object", required = true) @PathVariable(name = "language-id") Long languageId,
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "datatype-id") Long datatypeId) {
    return ResponseEntity.status(HttpStatus.OK).body(languageDatatypeService.findById(languageId, datatypeId));
  }

  /**
   * create.
   * 
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new languageDatatype object")
  @ApiResponse(responseCode = "201", content = { @Content(schema = @Schema(implementation = LanguageDatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/language-datatypes")
  public ResponseEntity<LanguageDatatypeDTO> create(
      @Validated(OrderedChecks.class) @RequestBody LanguageDatatypeDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(languageDatatypeService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @param dto        DTO object.
   * @param result     binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a languageDatatype object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = LanguageDatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/language-datatypes/{language-id}/{datatype-id}")
  public ResponseEntity<LanguageDatatypeDTO> update(
      @Parameter(description = "Id of language object", required = true) @PathVariable(name = "language-id") Long languageId,
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "datatype-id") Long datatypeId,
      @Validated(OrderedChecks.class) @RequestBody LanguageDatatypeDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(languageDatatypeService.update(languageId, datatypeId, dto, result));
  }

  /**
   * delete.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a languageDatatype object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = LanguageDatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/language-datatypes/{language-id}/{datatype-id}")
  public ResponseEntity<LanguageDatatypeDTO> delete(
      @Parameter(description = "Id of language object", required = true) @PathVariable(name = "language-id") Long languageId,
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "datatype-id") Long datatypeId) {
    return ResponseEntity.status(HttpStatus.OK).body(languageDatatypeService.delete(languageId, datatypeId));
  }
}
