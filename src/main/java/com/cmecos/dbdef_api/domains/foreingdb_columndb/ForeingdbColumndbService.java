package com.cmecos.dbdef_api.domains.foreingdb_columndb;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.PagedModel;
import org.springframework.validation.BindingResult;

/**
 * ForeingdbColumndb Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface ForeingdbColumndbService {

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  PagedModel<ForeingdbColumndbDTO> findAll(final Pageable pageable);

  /**
   * find by id.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return DTO entity.
   */
  ForeingdbColumndbDTO findById(final Long foreingdbId, final Long tabledbId, final Long columndbId);

  /**
   * create.
   * 
   * @param dto    DTO entity.
   * @param result binding result of the DTO..
   * @return DTO of the created entity.
   */
  ForeingdbColumndbDTO create(final ForeingdbColumndbDTO dto, final BindingResult result);

  /**
   * update.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @param dto         DTO entity.
   * @param result      binding result of the DTO.
   * @return DTO of the updated entity.
   */
  ForeingdbColumndbDTO update(
      final Long foreingdbId,
      final Long tabledbId,
      final Long columndbId,
      final ForeingdbColumndbDTO dto,
      final BindingResult result);

  /**
   * delete.
   * 
   * @param foreingdbId foreingdb id.
   * @param tabledbId   tabledb id.
   * @param columndbId  columndb id.
   * @return DTO of the deleted entity.
   */
  ForeingdbColumndbDTO delete(final Long foreingdbId, final Long tabledbId, final Long columndbId);
}