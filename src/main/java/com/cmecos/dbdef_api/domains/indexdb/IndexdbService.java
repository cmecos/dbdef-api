package com.cmecos.dbdef_api.domains.indexdb;


import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Indexdb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface IndexdbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<IndexdbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  IndexdbDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  IndexdbDTO create(final IndexdbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  IndexdbDTO update(final Long id, final IndexdbDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  IndexdbDTO delete(final Long id);
}