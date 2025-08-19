package com.cmecos.dbdef_api.domains.language_datatype;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * LanguageDatatype Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface LanguageDatatypeService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<LanguageDatatypeDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return DTO entity.
   */
  LanguageDatatypeDTO findById(final Long languageId, final Long datatypeId);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  LanguageDatatypeDTO create(final LanguageDatatypeDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  LanguageDatatypeDTO update(
    final Long languageId, 
    final Long datatypeId,
    final LanguageDatatypeDTO dto, 
    final BindingResult result);

  /**
   * delete.
   * 
   * @param languageId language id.
   * @param datatypeId datatype id.
   * @return DTO of the deleted entity.
   */
  LanguageDatatypeDTO delete(final Long languageId, final Long datatypeId);
}