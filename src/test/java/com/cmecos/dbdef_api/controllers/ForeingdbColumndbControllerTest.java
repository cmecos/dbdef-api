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
import com.cmecos.dbdef_api.domains.foreingdb_columndb.ForeingdbColumndbDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class ForeingdbColumndbControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  ForeingdbColumndbDTO foreingdbColumndbDTO;

  @BeforeEach
  void setup() {
    foreingdbColumndbDTO = ForeingdbColumndbDTO.builder()
        .foreingdbId(1L)
        .tabledbId(4L)
        .columndbId(9L)
        .position(1)
        .fkTabledbId(2L)
        .fkColumndbId(1L)
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.foreingdbColumndbDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}",
            foreingdbColumndbDTO.getForeingdbId(), foreingdbColumndbDTO.getTabledbId(), foreingdbColumndbDTO.getColumndbId())
            .param("foreingdb-id", foreingdbColumndbDTO.getForeingdbId().toString())
            .param("tabledb-id", foreingdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", foreingdbColumndbDTO.getColumndbId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.foreingdbId", is(foreingdbColumndbDTO.getForeingdbId().intValue())))
        .andExpect(jsonPath("$.tabledbId", is(foreingdbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(foreingdbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Find by id Not Found.")
  void findByAppAndCodeNotFound() throws Exception {
    System.out.println("Controller IT: Find by id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}", "0", "0", "0")
            .param("foreingdb-id", "0")
            .param("tabledb-id", "0")
            .param("columndb-id", "0"));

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

    // Prepare DTO for creation
    foreingdbColumndbDTO.setForeingdbId(1L);
    foreingdbColumndbDTO.setTabledbId(4L);
    foreingdbColumndbDTO.setColumndbId(1L);
    foreingdbColumndbDTO.setPosition(2);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.foreingdbId", is(foreingdbColumndbDTO.getForeingdbId().intValue())))
        .andExpect(jsonPath("$.tabledbId", is(foreingdbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(foreingdbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // Prepare DTO for creation with missing fields
    foreingdbColumndbDTO.setTabledbId(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/foreingdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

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
        .perform(post("/api/v1/foreingdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create unique foreingdb id and position.")
  void createUniqueIndexdbIdAndPositionTest() throws Exception {
    System.out.println("Controller IT: Create unique foreingdb id and position.");

    // Prepare DTO for creation with existing foreingdbId and position
    foreingdbColumndbDTO.setColumndbId(2L);
    foreingdbColumndbDTO.setPosition(1);

    // action
    ResultActions response = mockMvc.perform(post("/api/v1/foreingdb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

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
    // Prepare DTO for update
    foreingdbColumndbDTO.setPosition(2);

    // action
    ResultActions response = mockMvc
        .perform(put("/api/v1/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}",
            foreingdbColumndbDTO.getForeingdbId(), foreingdbColumndbDTO.getTabledbId(), foreingdbColumndbDTO.getColumndbId())
            .param("foreingdb-id", foreingdbColumndbDTO.getForeingdbId().toString())
            .param("tabledb-id", foreingdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", foreingdbColumndbDTO.getColumndbId().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.position", is(foreingdbColumndbDTO.getPosition())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // Prepare DTO for deletion
    foreingdbColumndbDTO.setForeingdbId(1L);
    foreingdbColumndbDTO.setTabledbId(4L);
    foreingdbColumndbDTO.setColumndbId(4L);
    foreingdbColumndbDTO.setPosition(3);

    // Create the foreingdbColumndbDTO before deletion
    mockMvc.perform(post("/api/v1/foreingdb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(foreingdbColumndbDTO)));

    // action
    ResultActions response = mockMvc
        .perform(delete("/api/v1/foreingdb-columndbs/{foreingdb-id}/{tabledb-id}/{columndb-id}",
            foreingdbColumndbDTO.getForeingdbId(), foreingdbColumndbDTO.getTabledbId(), foreingdbColumndbDTO.getColumndbId())
            .param("foreingdb-id", foreingdbColumndbDTO.getForeingdbId().toString())
            .param("tabledb-id", foreingdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", foreingdbColumndbDTO.getColumndbId().toString()));
            
    // verify
    response
        .andDo(print())
        .andExpect(status().isOk());
  }
}