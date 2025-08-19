package com.cmecos.dbdef_api.domains.language;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * Language Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface LanguageService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<LanguageDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  LanguageDTO findById(final Long id);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  LanguageDTO create(final LanguageDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param id     entity id.
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the updated entity.
   */
  LanguageDTO update(final Long id, final LanguageDTO dto, final BindingResult result);

  /**
   * delete.
   * 
   * @param id entity id..
   * @return DTO of the deleted entity.
   */
  LanguageDTO delete(final Long id);
}