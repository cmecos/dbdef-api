package com.cmecos.dbdef_api.domains.indexdb_columndb;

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
 * IndexdbColumndb Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "IndexdbColumndb", description = "IndexdbColumndb management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class IndexdbColumndbController {

  private final IndexdbColumndbService indexdbColumndbService;

  /**
   * Find all.
   * 
   * @param pageable      pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all IndexdbColumndb objects")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/indexdb-columndbs")
  public ResponseEntity<PagedModel<IndexdbColumndbDTO>> findAll(
      @ParameterObject @PageableDefault(sort = {"indexdb.code", "position"}) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbColumndbService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a IndexdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<IndexdbColumndbDTO> findById(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "indexdb-id") Long indexdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbColumndbService.findById(indexdbId, tabledbId, columndbId));
  }

  /**
   * create.
   * 
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new IndexdbColumndb object")
  @ApiResponse(responseCode = "201", content = {
      @Content(schema = @Schema(implementation = IndexdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/indexdb-columndbs")
  public ResponseEntity<IndexdbColumndbDTO> create(
      @Validated(OrderedChecks.class) @RequestBody IndexdbColumndbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(indexdbColumndbService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @param dto        DTO object.
   * @param result     binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a IndexdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<IndexdbColumndbDTO> update(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "indexdb-id") Long indexdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId,
      @Validated(OrderedChecks.class) @RequestBody IndexdbColumndbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbColumndbService.update(indexdbId, tabledbId, columndbId, dto, result));
  }

  /**
   * delete.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a IndexdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = IndexdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<IndexdbColumndbDTO> delete(
      @Parameter(description = "Id of indexdb object", required = true) @PathVariable(name = "indexdb-id") Long indexdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId) {
    return ResponseEntity.status(HttpStatus.OK).body(indexdbColumndbService.delete(indexdbId, tabledbId, columndbId));
  }
}
