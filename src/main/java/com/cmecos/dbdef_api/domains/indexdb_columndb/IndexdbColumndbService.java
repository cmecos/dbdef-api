package com.cmecos.dbdef_api.domains.indexdb_columndb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * IndexdbColumndb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface IndexdbColumndbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<IndexdbColumndbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @return DTO entity.
   */
  IndexdbColumndbDTO findById(final Long indexdbId, final Long tabledbId, final Long columndbId);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  IndexdbColumndbDTO create(final IndexdbColumndbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param indexdbId  indexdb id.
   * @param tabledbId  tabledb id.
   * @param columndbId columndb id.
   * @param dto        DTO entity.
   * @param result     binding result of the DTO.
   * @return DTO of the updated entity.
   */
  IndexdbColumndbDTO update(
    final Long indexdbId,
    final Long tabledbId,
    final Long columndbId,
    final IndexdbColumndbDTO dto,
    final BindingResult result);

  /**
   * delete.
   * 
   * @param indexdbId indexdb id.
   * @param tabledbId tabledb id.
   * @param columndbId columndb id.
   * @return DTO of the deleted entity.
   */
  IndexdbColumndbDTO delete(final Long indexdbId, final Long tabledbId, final Long columndbId);
}