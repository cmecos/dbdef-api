package com.cmecos.dbdef_api.domains.source;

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
 * Source Controller
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Tag(name = "Source", description = "Source management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
@SecurityRequirement(name = "Keycloak")
public class SourceController {

  private final SourceService sourceService;

  /**
   * Get source code by tabledb and language id
   * 
   * @param tabledbId tabledb id.
   * @param languageId Id of language entity
   * @return ResponseEntity DTO in the body.
   */
  @Operation(summary = "Get source code by tabledb and language id")
  @ApiResponse(responseCode = "200", content = {
      @Content(schema = @Schema(implementation = SourceDTO.class), mediaType = MediaType.APPLICATION_JSON_VALUE) })
  @ApiResponse(responseCode = "404", content = { @Content(schema = @Schema()) })
  @GetMapping("/tabledbs/{tabledbId}/languages/{languageId}/sources")
  public ResponseEntity<SourceDTO> getSourceCode(
      @Parameter(description = "Id of tabledb object", required = true) @PathVariable(name = "tabledbId") Long tabledbId,
      @Parameter(description = "Id of language object", required = true) @PathVariable(name = "languageId") Long languageId) {
    return ResponseEntity.status(HttpStatus.OK).body(sourceService.getSourceCode(tabledbId, languageId));
  }
}
