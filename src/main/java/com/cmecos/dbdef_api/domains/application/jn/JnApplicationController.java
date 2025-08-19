package com.cmecos.dbdef_api.domains.application.jn;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * JnApplication Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "JnApplication", description = "Journal Application management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class JnApplicationController {

  private final JnApplicationService jnApplicationService;

  /**
   * Find all.
   * 
   * @param pageable pagination information.
   * @return ResponseEntity PagedModel of DTOs in the body.
   */
  @Operation(summary = "Get all journal application objects")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = JnApplicationDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/jn-applications")
  public ResponseEntity<PagedModel<JnApplicationDTO>> findAll(
      @ParameterObject @PageableDefault(sort = { "jnId" }) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(jnApplicationService.findAll(pageable));
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return ResponseEntity DTO in the body..
   */
  @Operation(summary = "Get a journal application object by id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = JnApplicationDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @GetMapping("/jn-applications/{id}")
  public ResponseEntity<PagedModel<JnApplicationDTO>> findById(
      @Parameter(description = "Id of journal application object", required = true) @PathVariable(name = "id") Long id,
      @ParameterObject @PageableDefault(sort = { "jnId" }) Pageable pageable) {
    return ResponseEntity.status(HttpStatus.OK).body(jnApplicationService.findById(id, pageable));
  }
}
