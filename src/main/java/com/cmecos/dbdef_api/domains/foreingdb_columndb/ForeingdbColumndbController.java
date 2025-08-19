package com.cmecos.dbdef_api.domains.foreingdb_columndb;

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
 * foreingdb Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "ForeingdbColumndb", description = "ForeingdbColumndb management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class ForeingdbColumndbController {

  private final ForeingdbColumndbService foreingdbColumndbService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all ForeingdbColumndb objects")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/foreingdb-columndbs")
  public ResponseEntity<PagedModel<ForeingdbColumndbDTO>> findAll(
      @ParameterObject @PageableDefault(sort = { "foreingdb.code", "position" }) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(foreingdbColumndbService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a ForeingdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<ForeingdbColumndbDTO> findById(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "foreingdb-id") Long foreingdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(foreingdbColumndbService.findById(foreingdbId, tabledbId, columndbId));
  }

  /**
   * create.
   * 
   * @param dto    DTO object
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new ForeingdbColumndb object")
  @ApiResponse(responseCode = "201", content = {
      @Content(schema = @Schema(implementation = ForeingdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/foreingdb-columndbs")
  public ResponseEntity<ForeingdbColumndbDTO> create(
      @Validated(OrderedChecks.class) @RequestBody ForeingdbColumndbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(foreingdbColumndbService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @param dto         DTO object
   * @param result      binding result of the DTO
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a ForeingdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<ForeingdbColumndbDTO> update(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "foreingdb-id") Long foreingdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId,
      @Validated(OrderedChecks.class) @RequestBody ForeingdbColumndbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(foreingdbColumndbService.update(foreingdbId, tabledbId, columndbId, dto, result));
  }

  /**
   * delete.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a ForeingdbColumndb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}")
  public ResponseEntity<ForeingdbColumndbDTO> delete(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "foreingdb-id") Long foreingdbId,
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledb-id") Long tabledbId,
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "columndb-id") Long columndbId) {
    return ResponseEntity.status(HttpStatus.OK)
        .body(foreingdbColumndbService.delete(foreingdbId, tabledbId, columndbId));
  }
}
     