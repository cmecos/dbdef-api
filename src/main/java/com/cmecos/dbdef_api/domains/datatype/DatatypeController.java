package com.cmecos.dbdef_api.domains.datatype;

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
 * Datatype Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "Datatype", description = "Datatype management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class DatatypeController {

  private final DatatypeService datatypeService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all datatype objects")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = DatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/datatypes")
  public ResponseEntity<PagedModel<DatatypeDTO>> findAll(
      @ParameterObject @PageableDefault(sort = {"code"}) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(datatypeService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get a datatype object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = DatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/datatypes/{id}")
  public ResponseEntity<DatatypeDTO> findById(
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(datatypeService.findById(id));
  }

  /**
   * create.
   * 
   * @param dto    DTO object
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Create a new datatype object")
  @ApiResponse(responseCode = "201", content = { @Content(schema = @Schema(implementation = DatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PostMapping("/datatypes")
  public ResponseEntity<DatatypeDTO> create(
      @Validated(OrderedChecks.class) @RequestBody DatatypeDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.CREATED).body(datatypeService.create(dto, result));
  }

  /**
   * update.
   * 
   * @param id     entity id
   * @param dto    DTO object
   * @param result binding result of the DTO.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Update a datatype object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = DatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @PutMapping("/datatypes/{id}")
  public ResponseEntity<DatatypeDTO> update(
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "id") Long id, 
      @Validated(OrderedChecks.class) @RequestBody DatatypeDTO dto, 
      BindingResult result) {
    return ResponseEntity.status(HttpStatus.OK).body(datatypeService.update(id, dto, result));
  }

  /**
   * delete.
   * 
   * @param id entity id.
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Delete a datatype object by id")
  @ApiResponse(responseCode = "200", content = { @Content(schema = @Schema(implementation = DatatypeDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @DeleteMapping("/datatypes/{id}")
  public ResponseEntity<DatatypeDTO> delete(
      @Parameter(description = "Id of datatype object", required = true) @PathVariable(name = "id") Long id) {
    return ResponseEntity.status(HttpStatus.OK).body(datatypeService.delete(id));
  }
}
