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
import com.cmecos.dbdef_api.domains.columndb.ColumndbDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class ColumndbControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  ColumndbDTO columndbDTO;

  @BeforeEach
  void setup() {
    columndbDTO = ColumndbDTO.builder()
        .id(1L)
        .applicationId(1L)
        .code("ID")
        .description("Identifier")
        .datatypeId(1L)
        .dataLength(null)
        .dataPrecision(null)
        .mandatory(true)
        .incremental(true)
        .defaultValue(null)
        .validValue(null)
        .position(1)
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.columndbDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/columndbs/{id}", columndbDTO.getId())
            .param("id", columndbDTO.getId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.code", is(columndbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(columndbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Find by id Not Found.")
  void findByAppAndCodeNotFound() throws Exception {
    System.out.println("Controller IT: Find by id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/columndbs/{id}", "0")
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

    // Prepare columndbDTO for creation
    columndbDTO.setCode("CREATE_TEST");
    columndbDTO.setDescription("DESCRIPTION_TEST");

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.code", is(columndbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(columndbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // Prepare columndbDTO for creation with invalid data
    columndbDTO.setCode(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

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
        .perform(post("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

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

    // Prepare columndbDTO for update
    columndbDTO.setCode("UPDATE_TEST");
    columndbDTO.setDescription("DESCRIPTION_TEST");

    // create first to get an ID
    ResultActions response = mockMvc
        .perform(post("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();

    // action
    columndbDTO.setCode("CODE_UPDATED");
    columndbDTO.setDescription("DESCRIPTION_UPDATED");
    response = mockMvc
        .perform(put("/api/v1/columndbs/{id}", id)
            .param("id", id.toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.code", is(columndbDTO.getCode())))
        .andExpect(jsonPath("$.description", is(columndbDTO.getDescription())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // Prepare columndbDTO for deletion
    columndbDTO.setCode("DELETE_TEST");
    columndbDTO.setDescription("DESCRIPTION_TEST");

    // create first to get an ID
    ResultActions response = mockMvc
        .perform(post("/api/v1/columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(columndbDTO)));

    // Extract id from the response
    String responseBody = response.andReturn().getResponse().getContentAsString();
    Long id = objectMapper.readTree(responseBody).get("id").asLong();

    // action
    response = mockMvc
        .perform(delete("/api/v1/columndbs/{id}", id)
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
        .perform(delete("/api/v1/columndbs/{id}", columndbDTO.getId())
            .param("id", columndbDTO.getId().toString()));
            
    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }
}
