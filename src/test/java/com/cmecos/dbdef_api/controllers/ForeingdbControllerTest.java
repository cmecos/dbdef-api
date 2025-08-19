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
import com.cmecos.dbdef_api.domains.foreingdb.ForeingdbDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class ForeingdbControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  ForeingdbDTO foreingdbDTO;

  @BeforeEach
  void setup() {
    foreingdbDTO = ForeingdbDTO.builder()
        .id(1L)
        .tabledbId(4L)
        .fkTabledbId(2L)
        .code("FK_LANGUAGE_DATATYPE_01")
        .description("LANGUAGE_ID")
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.foreingdbDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdbs/{id}", foreingdbDTO.getId())
            .param("id", foreingdbDTO.getId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.code", is(foreingdbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(foreingdbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Find by Id Not Found.")
  void findByAppAndCodeNotFound() throws Exception {
    System.out.println("Controller IT: Find by Id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdbs/{id}", "0")
            .param("id", "0")
            .contentType(MediaType.APPLICATION_JSON));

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

    // Prepare ForeingdbDTO for creation
    foreingdbDTO.setCode("CREATE_TEST");
    foreingdbDTO.setDescription("DESCRIPTION_TEST");

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.code", is(foreingdbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(foreingdbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // Prepare ForeingdbDTO for creation with null code
    foreingdbDTO.setCode(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create unique code.")
  void createUniqueCodeTest() throws Exception {
    System.out.println("Controller IT: Create unique code.");

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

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

    // Prepare ForeingdbDTO for creation
    foreingdbDTO.setCode("UPDATE_TEST");
    foreingdbDTO.setDescription("DESCRIPTION_TEST");

    // create the ForeingdbDTO for update
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();

    // action
    foreingdbDTO.setCode("CODE_UPDATED");
    foreingdbDTO.setDescription("DESCRIPTION_UPDATED");
    response = mockMvc
        .perform(put("/api/v1/foreingdbs/{id}", id)
            .param("id", id.toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.code", is(foreingdbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(foreingdbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // Prepare ForeingdbDTO for creation
    foreingdbDTO.setCode("DELETE_TEST");
    foreingdbDTO.setDescription("DESCRIPTION_TEST");

    // create the ForeingdbDTO for deletion
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();

    // action
    response = mockMvc
        .perform(delete("/api/v1/foreingdbs/{id}", id)
            .param("id", id.toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk());
  }

  @Test
  @DisplayName("Controller IT: Delete References.")
  @Rollback(value = true)
  void deleteReferencesTest() throws Exception {
    System.out.println("Controller IT: Delete References.");

    // action
    ResultActions response = mockMvc
        .perform(delete("/api/v1/foreingdbs/{id}", foreingdbDTO.getId())
            .param("id", foreingdbDTO.getId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }
}
  