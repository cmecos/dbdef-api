package com.cmecos.dbdef_api.domains.foreingdb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Foreingdb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface ForeingdbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<ForeingdbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  ForeingdbDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  ForeingdbDTO create(final ForeingdbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  ForeingdbDTO update(final Long id, final ForeingdbDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  ForeingdbDTO delete(final Long id);
}