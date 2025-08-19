package com.cmecos.dbdef_api.domains.tabledb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Tabledb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface TabledbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<TabledbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  TabledbDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  TabledbDTO create(final TabledbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  TabledbDTO update(final Long id, final TabledbDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  TabledbDTO delete(final Long id);
}