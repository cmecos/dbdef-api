package com.cmecos.dbdef_api.domains.application;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Application Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface ApplicationService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<ApplicationDTO> findAll(final Pageable pageable);


  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  ApplicationDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  ApplicationDTO create(final ApplicationDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  ApplicationDTO update(final Long id, final ApplicationDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  ApplicationDTO delete(final Long id);
}