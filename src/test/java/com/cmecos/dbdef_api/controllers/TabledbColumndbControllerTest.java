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
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndbDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // to ignore security
@Transactional
class TabledbColumndbControllerTest extends AbstractContainer {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private ObjectMapper objectMapper;

  TabledbColumndbDTO tabledbColumndbDTO;

  @BeforeEach
  void setup() {
    tabledbColumndbDTO = TabledbColumndbDTO.builder()
        .tabledbId(1L)
        .columndbId(1L)
        .position(1)
        .primaryKey(true)
        .mandatory(true)
        .incremental(true)
        .defaultValue(null)
        .validValue(null)
        .build();
  }

  @Test
  @DisplayName("Controller IT: Find all.")
  void findAll() throws Exception {
    System.out.println("Controller IT: Find all.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .param("page", "0")
            .param("size", "1"));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$._embedded.tabledbColumndbDTOList", hasSize(1)));
  }

  @Test
  @DisplayName("Controller IT: Find by id.")
  void findById() throws Exception {
    System.out.println("Controller IT: Find by id.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledb-columndbs/{tabledb-id}/{columndb-id}", 
          tabledbColumndbDTO.getTabledbId(), tabledbColumndbDTO.getColumndbId())
            .param("tabledb-id", tabledbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", tabledbColumndbDTO.getColumndbId().toString()));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.tabledbId", is(tabledbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(tabledbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Find by Id Not Found.")
  void findByAppAndCodeNotFound() throws Exception {
    System.out.println("Controller IT: Find by Id Not Found.");

    // action
    ResultActions response = mockMvc
        .perform(get("/api/v1/tabledb-columndbs/{tabledb-id}/{columndb-id}", "0", "0")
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

    // prepare data for creation
    tabledbColumndbDTO.setTabledbId(1L);
    tabledbColumndbDTO.setColumndbId(10L);
    tabledbColumndbDTO.setPosition(10);

    // action
    ResultActions response = mockMvc.perform(post("/api/v1/tabledb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.tabledbId", is(tabledbColumndbDTO.getTabledbId().intValue())))
        .andExpect(jsonPath("$.columndbId", is(tabledbColumndbDTO.getColumndbId().intValue())));
  }

  @Test
  @DisplayName("Controller IT: Create validation dto.")
  void createValidationTest() throws Exception {
    System.out.println("Controller IT: Create validation dto.");

    // prepare data for validation
    tabledbColumndbDTO.setTabledbId(null);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/tabledb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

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
        .perform(post("/api/v1/tabledb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Create unique tabledb id and position.")
  void createUniqueTabledbIdAndPositionTest() throws Exception {
    System.out.println("Controller IT: Create unique tabledb id and position.");

    // prepare data for validation
    tabledbColumndbDTO.setColumndbId(11L);
    tabledbColumndbDTO.setPosition(1);

    // action
    ResultActions response = mockMvc
        .perform(post("/api/v1/tabledb-columndbs")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }

  @Test
  @DisplayName("Controller IT: Update.")
  void updateTest() throws Exception {
    System.out.println("Controller IT: Update.");

    // prepare data for update
    tabledbColumndbDTO.setPosition(12);

    // action
    ResultActions response = mockMvc
        .perform(put("/api/v1/tabledb-columndbs/{tabledb-id}/{columndb-id}", 
          tabledbColumndbDTO.getTabledbId(), tabledbColumndbDTO.getColumndbId())
            .param("tabledb-id", tabledbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", tabledbColumndbDTO.getColumndbId().toString())
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

    // verify
    response
        .andDo(print())
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.position", is(tabledbColumndbDTO.getPosition())));
  }

  @Test
  @DisplayName("Controller IT: Delete.")
  @Rollback(value = true)
  void deleteTest() throws Exception {
    System.out.println("Controller IT: Delete.");

    // prepare data for deletion
    tabledbColumndbDTO.setTabledbId(1L);
    tabledbColumndbDTO.setColumndbId(13L);
    tabledbColumndbDTO.setPosition(13);

    // create the entity first
    mockMvc.perform(post("/api/v1/tabledb-columndbs")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(tabledbColumndbDTO)));

    // action
    ResultActions response = mockMvc
        .perform(delete("/api/v1/tabledb-columndbs/{tabledb-id}/{columndb-id}", 
          tabledbColumndbDTO.getTabledbId(), tabledbColumndbDTO.getColumndbId())
            .param("tabledb-id", tabledbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", tabledbColumndbDTO.getColumndbId().toString()));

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

    // prepare data for deletion
    tabledbColumndbDTO.setColumndbId(2L);

    // action
    ResultActions response = mockMvc
        .perform(delete("/api/v1/tabledb-columndbs/{tabledb-id}/{columndb-id}", 
          tabledbColumndbDTO.getTabledbId(), tabledbColumndbDTO.getColumndbId())
            .param("tabledb-id", tabledbColumndbDTO.getTabledbId().toString())
            .param("columndb-id", tabledbColumndbDTO.getColumndbId().toString()));
            
    // verify
    response
        .andDo(print())
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.code", is("400")))
        .andExpect(jsonPath("$.type", is("ERROR")));
  }
}
