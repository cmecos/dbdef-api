package com.cmecos.dbdef_api.domains.columndb;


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
 * Columndb Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "Columndb", description = "Columndb management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class ColumndbController {

  private final ColumndbService columndbService;

  /**
   * find all.
   * 
   * @param pageable      pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all columndb objects")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = ColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/columndbs")
  public ResponseEntity<PagedModel<ColumndbDTO>> findAll(
      @ParameterObject @PageableDefault(sort = {"code"}) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(columndbService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a columndb object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = ColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/columndbs/{id}")
  public ResponseEntity<ColumndbDTO> findById(
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(columndbService.findById(id));
  }

  /**
   * create.
   * 
   * @param dto DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new columndb object")
  @ApiResponse(responseCode = "201", content = { @Content(schema = @Schema(implementation = ColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/columndbs")
  public ResponseEntity<ColumndbDTO> create(
      @Validated(OrderedChecks.class) @RequestBody ColumndbDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(columndbService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO object.
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a columndb object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = ColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/columndbs/{id}")
  public ResponseEntity<ColumndbDTO> update(
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "id") Long id, 
      @Validated(OrderedChecks.class) @RequestBody ColumndbDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(columndbService.update(id, dto, result));
  }

  /**
   * delete.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a columndb object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = ColumndbDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/columndbs/{id}")
  public ResponseEntity<ColumndbDTO> delete(
      @Parameter(description = "Id of columndb object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(columndbService.delete(id));
  }
}
