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
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndbDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class IndexdbColumndbControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  IndexdbColumndbDTO indexdbColumndbDTO;

  @BeforeEach
  void setup() {
    indexdbColumndbDTO = IndexdbColumndbDTO.builder()
        .indexdbId(1L )
        .tabledbId(1L)
        .columndbId(2L)
        .position(1)
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/indexdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

      // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.indexdbColumndbDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}",
          indexdbColumndbDTO.getIndexdbId(), indexdbColumndbDTO.getTabledbId(), indexdbColumndbDTO.getColumndbId())
            .param("indexdb-id", indexdbColumndbDTO.getIndexdbId().toString())
            .param("tabledb-id", indexdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", indexdbColumndbDTO.getColumndbId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.indexdbId", is(indexdbColumndbDTO.getIndexdbId().intValue())))
        .andExpect(jsonPath("$.tabledbId", is(indexdbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(indexdbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Find by id Not Found.")
  void findByAppAndCodeNotFound() throws Exception {
    System.out.println("Controller IT: Find by id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}", "0", "0", "0")
            .param("indexdb-id", "0")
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

    // prepare IndexdbColumndbDTO for creation
    indexdbColumndbDTO.setIndexdbId(1L);
    indexdbColumndbDTO.setTabledbId(1L);
    indexdbColumndbDTO.setColumndbId(1L);
    indexdbColumndbDTO.setPosition(2);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/indexdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.indexdbId", is(indexdbColumndbDTO.getIndexdbId().intValue())))
        .andExpect(jsonPath("$.tabledbId", is(indexdbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(indexdbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // prepare IndexdbColumndbDTO for creation with missing fields
    indexdbColumndbDTO.setTabledbId(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/indexdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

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
        .perform(post("/api/v1/indexdb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create unique indexdb id and position.")
  void createUniqueIndexdbIdAndPositionTest() throws Exception {
    System.out.println("Controller IT: Create unique indexdb id and position.");

    // prepare IndexdbColumndbDTO for creation with existing indexdbId and position
    indexdbColumndbDTO.setColumndbId(3L);
    indexdbColumndbDTO.setPosition(1);

    // action
    ResultActions response = mockMvc.perform(post("/api/v1/indexdb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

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

    // prepare IndexdbColumndbDTO for update
    indexdbColumndbDTO.setPosition(10);

    // action
    ResultActions response = mockMvc
        .perform(put("/api/v1/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}",
          indexdbColumndbDTO.getIndexdbId(), indexdbColumndbDTO.getTabledbId(), indexdbColumndbDTO.getColumndbId())
            .param("indexdb-id", indexdbColumndbDTO.getIndexdbId().toString())
            .param("tabledb-id", indexdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", indexdbColumndbDTO.getColumndbId().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.position", is(indexdbColumndbDTO.getPosition())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // Create first to delete
    indexdbColumndbDTO.setIndexdbId(1L);
    indexdbColumndbDTO.setTabledbId(2L);
    indexdbColumndbDTO.setColumndbId(2L);
    indexdbColumndbDTO.setPosition(11);

    // Create the IndexdbColumndbDTO to be deleted
    mockMvc.perform(post("/api/v1/indexdb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(indexdbColumndbDTO)));

    // action
    ResultActions response = mockMvc
        .perform(delete("/api/v1/indexdb-columndbs/{indexdb-id}/{tabledb-id}/{columndb-id}",
          indexdbColumndbDTO.getIndexdbId(), indexdbColumndbDTO.getTabledbId(), indexdbColumndbDTO.getColumndbId())
            .param("indexdb-id", indexdbColumndbDTO.getIndexdbId().toString())
            .param("tabledb-id", indexdbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", indexdbColumndbDTO.getColumndbId().toString()));
            
    // verify
    response
        .andDo(print())
        .andExpect(status().isOk());
  }
}