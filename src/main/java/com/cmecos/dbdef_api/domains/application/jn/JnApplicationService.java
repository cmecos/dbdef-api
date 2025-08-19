package com.cmecos.dbdef_api.domains.application.jn;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;

/**
 * JnApplication Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface JnApplicationService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<JnApplicationDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  PagedModel<JnApplicationDTO> findById(final Long id, final Pageable pageable);
}