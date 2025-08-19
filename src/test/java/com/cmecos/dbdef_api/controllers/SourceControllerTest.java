package com.cmecos.dbdef_api.controllers;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import com.cmecos.dbdef_api.container.AbstractContainer;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class SourceControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;

  @org.junit.jupiter.params.ParameterizedTest
  @org.junit.jupiter.params.provider.MethodSource("provideTabledbIdAndLanguageId")
  @DisplayName("Controller IT: Generate source code for various tables and languages.")
  void generateSourceForTableAndLanguage(Long tabledbId, Long languageId) throws Exception {
    System.out.printf("Controller IT: Generate source code for tabledbId=%d and languageId=%d.%n", tabledbId, languageId);

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledbs/{tabledbId}/languages/{languageId}/sources", tabledbId, languageId)
            .contentType(MediaType.APPLICATION_JSON));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.tabledbId", is(tabledbId.intValue())))
        .andExpect(jsonPath("$.languageId", is(languageId.intValue())))
        .andExpect(jsonPath("$.sourceCode", notNullValue()))
        .andExpect(jsonPath("$.sourceCode").isString());
  }

  private static java.util.stream.Stream<org.junit.jupiter.params.provider.Arguments> provideTabledbIdAndLanguageId() {
    return java.util.stream.Stream.of(
        org.junit.jupiter.params.provider.Arguments.of(1L, 1L), // APPLICATION table, JAVA
        org.junit.jupiter.params.provider.Arguments.of(2L, 2L), // LANGUAGE table, SQL
        org.junit.jupiter.params.provider.Arguments.of(3L, 3L)  // DATATYPE table, LIQUIBASE
    );
  }

  @Test
  @DisplayName("Controller IT: Table not found returns 404.")
  void generateSourceForNonExistentTable() throws Exception {
    System.out.println("Controller IT: Table not found returns 404.");
    
    // Use non-existent tabledbId and valid languageId
    Long nonExistentTabledbId = 999L;
    Long languageId = 1L;
    
    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledbs/{tabledbId}/languages/{languageId}/sources", nonExistentTabledbId, languageId)
            .contentType(MediaType.APPLICATION_JSON));
    
    // verify
    response
        .andDo(print())
        .andExpect(status().isNotFound());
  }

  @Test
  @DisplayName("Controller IT: Language not found returns 404.")
  void generateSourceForNonExistentLanguage() throws Exception {
    System.out.println("Controller IT: Language not found returns 404.");
    
    // Use valid tabledbId and non-existent languageId
    Long tabledbId = 1L;
    Long nonExistentLanguageId = 999L;
    
    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledbs/{tabledbId}/languages/{languageId}/sources", tabledbId, nonExistentLanguageId)
            .contentType(MediaType.APPLICATION_JSON));
    
    // verify
    response
        .andDo(print())
        .andExpect(status().isNotFound());
  }

  @Test
  @DisplayName("Controller IT: Generate source with different valid combinations.")
  void generateSourceForDifferentCombinations() throws Exception {
    System.out.println("Controller IT: Generate source with different valid combinations.");
    
    // Test multiple valid combinations to ensure the service works with different data
    Long[][] combinations = {
        {1L, 2L}, // APPLICATION table with SQL
        {2L, 1L}, // LANGUAGE table with JAVA
        {2L, 3L}, // LANGUAGE table with LIQUIBASE
        {3L, 1L}, // DATATYPE table with JAVA
    };
    
    for (Long[] combination : combinations) {
      Long tabledbId = combination[0];
      Long languageId = combination[1];
      
      // action
      ResultActions response = mockMvc
          .perform(get("/api/v1/tabledbs/{tabledbId}/languages/{languageId}/sources", tabledbId, languageId)
              .contentType(MediaType.APPLICATION_JSON));
      
      // verify
      response
          .andDo(print())
          .andExpect(status().isOk())
          .andExpect(jsonPath("$.tabledbId", is(tabledbId.intValue())))
          .andExpect(jsonPath("$.languageId", is(languageId.intValue())))
          .andExpect(jsonPath("$.sourceCode", notNullValue()));
    }
  }
}
