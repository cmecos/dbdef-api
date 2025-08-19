package com.cmecos.dbdef_api.domains.foreingdb;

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
 * Foreingdb Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "Foreingdb", description = "Foreingdb management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class ForeingdbController {

  private final ForeingdbService foreingdbService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all foreingdb objects")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/foreingdbs")
  public ResponseEntity<PagedModel<ForeingdbDTO>> findAll(
      @ParameterObject @PageableDefault(sort = { "code" }) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(foreingdbService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a foreingdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/foreingdbs/{id}")
  public ResponseEntity<ForeingdbDTO> findById(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(foreingdbService.findById(id));
  }

  /**
   * create.
   * 
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new foreingdb object")
  @ApiResponse(responseCode = "201", content = {
      @Content(schema = @Schema(implementation = ForeingdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/foreingdbs")
  public ResponseEntity<ForeingdbDTO> create(
      @Validated(OrderedChecks.class) @RequestBody ForeingdbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(foreingdbService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a foreingdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/foreingdbs/{id}")
  public ResponseEntity<ForeingdbDTO> update(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "id") Long id,
      @Validated(OrderedChecks.class) @RequestBody ForeingdbDTO dto,
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(foreingdbService.update(id, dto, result));
  }

  /**
   * delete.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a foreingdb object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = ForeingdbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/foreingdbs/{id}")
  public ResponseEntity<ForeingdbDTO> delete(
      @Parameter(description = "Id of foreingdb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(foreingdbService.delete(id));
  }
}
  