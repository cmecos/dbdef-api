package com.cmecos.dbdef_api.domains.columndb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Columndb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface ColumndbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<ColumndbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  ColumndbDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  ColumndbDTO create(final ColumndbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  ColumndbDTO update(final Long id, final ColumndbDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  ColumndbDTO delete(final Long id);
}