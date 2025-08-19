package com.cmecos.dbdef_api.controllers;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import com.cmecos.dbdef_api.container.AbstractContainer;
import com.cmecos.dbdef_api.domains.language.LanguageDTO;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatypeDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class LanguageDatatypeControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  LanguageDatatypeDTO languageDatatypeDTO;

  @BeforeEach
  void setup() {
    languageDatatypeDTO = LanguageDatatypeDTO.builder()
        .languageId(1L)
        .datatypeId(1L)
        .type("Long")
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/language-datatypes")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.languageDatatypeDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/language-datatypes/{language-id}/{datatype-id}", 
          languageDatatypeDTO.getLanguageId(), languageDatatypeDTO.getDatatypeId())
            .param("language-id", languageDatatypeDTO.getLanguageId().toString())
            .param("datatype-id", languageDatatypeDTO.getDatatypeId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.languageId", is(languageDatatypeDTO.getLanguageId().intValue())))
        .andExpect(jsonPath("$.datatypeId", is(languageDatatypeDTO.getDatatypeId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Find by id Not Found.")
  void findByIdNotFound() throws Exception {
    System.out.println("Controller IT: Find by id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/language-datatypes/{language-id}/{datatype-id}", "0", "0")
            .param("language-id", "0")
            .param("datatype-id", "0"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.code", is("404")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create.")
  void createTest() throws Exception {
    System.out.println("Controller IT: Create.");

    // prepare data
    LanguageDTO languageDTO = LanguageDTO.builder()
        .code("CREATE_TEST")
        .description("Test Language")
        .build();

    // create language first
    ResultActions response = mockMvc
        .perform(post("/api/v1/languages")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(languageDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();
    languageDatatypeDTO.setLanguageId(id);

    // action
    response = mockMvc.perform(post("/api/v1/language-datatypes")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(languageDatatypeDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.languageId", is(id.intValue())))
        .andExpect(jsonPath("$.datatypeId", is(languageDatatypeDTO.getDatatypeId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // prepare data for validation
    languageDatatypeDTO.setLanguageId(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/language-datatypes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(languageDatatypeDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create unique id.")
  void createUniqueIdTest() throws Exception {
    System.out.println("Controller IT: Create unique id.");

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/language-datatypes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(languageDatatypeDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Update Target Test.")
  void updateTest() throws Exception {
    System.out.println("Controller IT: Update Target Test.");

    // action
    languageDatatypeDTO.setType("UPDATED");
    ResultActions response = mockMvc
        .perform(put("/api/v1/language-datatypes/{language-id}/{datatype-id}", 
          languageDatatypeDTO.getLanguageId(), languageDatatypeDTO.getDatatypeId())
            .param("language-id", languageDatatypeDTO.getLanguageId().toString())
            .param("datatype-id", languageDatatypeDTO.getDatatypeId().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(languageDatatypeDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.type", is(languageDatatypeDTO.getType())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // prepare data
    LanguageDTO languageDTO = LanguageDTO.builder()
        .code("DELETE_TEST")
        .description("Test Language")
        .build();

    // create language first
    ResultActions response = mockMvc
        .perform(post("/api/v1/languages")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(languageDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();

    // set the language id for the languageDatatypeDTO
    languageDatatypeDTO.setLanguageId(id);

    // create the language datatype first
    mockMvc.perform(post("/api/v1/language-datatypes")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(languageDatatypeDTO)));

    // action
    response = mockMvc
        .perform(delete("/api/v1/language-datatypes/{language-id}/{datatype-id}", id, languageDatatypeDTO.getDatatypeId())
            .param("language-id", id.toString())
            .param("datatype-id", languageDatatypeDTO.getDatatypeId().toString()));
            
    // verify
    response
        .andDo(print())
        .andExpect(status().isOk());
  }
}
