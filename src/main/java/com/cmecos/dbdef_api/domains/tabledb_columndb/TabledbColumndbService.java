package com.cmecos.dbdef_api.domains.tabledb_columndb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * TabledbColumndb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface TabledbColumndbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<TabledbColumndbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO entity.
   */
  TabledbColumndbDTO findById(final Long tabledbId, final Long columndbId);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  TabledbColumndbDTO create(final TabledbColumndbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  TabledbColumndbDTO update(
    final Long tabledbId, 
    final Long columndbId,
    final TabledbColumndbDTO dto,
    final BindingResult result);

  /**
   * delete.
   * 
   * @param tabledbId tabledb id.
   * @param columndbId columndb id.
   * @return DTO of the deleted entity.
   */
  TabledbColumndbDTO delete(final Long tabledbId, final Long columndbId);
}