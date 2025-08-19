package com.cmecos.dbdef_api.domains.indexdb;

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
 * Indexdb Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "Indexdb", description = "Indexdb management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class IndexdbController {

  private final IndexdbService indexdbService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all indexdb objects")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/indexdbs")
  public ResponseEntity<PagedModel<IndexdbDTO>> findAll(
      @ParameterObject @PageableDefault(sort = {"code"}) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a indexdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/indexdbs/{id}")
  public ResponseEntity<IndexdbDTO> findById(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbService.findById(id));
  }

  /**
   * create.
   * 
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new indexdb object")
  @ApiResponse(responseCode = "201", content = {
      @Content(schema = @Schema(implementation = IndexdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/indexdbs")
  public ResponseEntity<IndexdbDTO> create(
      @Validated(OrderedChecks.class) @RequestBody IndexdbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(indexdbService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a indexdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/indexdbs/{id}")
  public ResponseEntity<IndexdbDTO> update(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "id") Long id,
      @Validated(OrderedChecks.class) @RequestBody IndexdbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbService.update(id, dto, result));
  }

  /**
   * delete.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a indexdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/indexdbs/{id}")
  public ResponseEntity<IndexdbDTO> delete(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbService.delete(id));
  }
}
