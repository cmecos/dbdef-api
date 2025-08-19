package com.cmecos.dbdef_api.domains.application.jn;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.PagedModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

/**
 * JnApplication Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class JnApplicationServiceImpl implements JnApplicationService {

  private final JnApplicationRepository jnApplicationRepository;
  private final JnApplicationAssembler jnApplicationAssembler;
  private final PagedResourcesAssembler<JnApplication> pagedResourcesAssembler;

  /**
   * find all.
   * 
   * @param pageable pagination information.
   * @return list of DTO entities.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<JnApplicationDTO> findAll(final Pageable pageable) {
    // Find entity
    final Page<JnApplication> page = jnApplicationRepository.findAll(pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(page, jnApplicationAssembler);
  }

  /**
   * find by id.
   * 
   * @param id entity id..
   * @return DTO entity.
   */
  @Override
  @Transactional(readOnly = true)
  public PagedModel<JnApplicationDTO> findById(final Long id, final Pageable pageable) {
    // Find entity
    final Page<JnApplication> page = jnApplicationRepository.findAllById(id, pageable);
    // Entity to DTO mapping
    return pagedResourcesAssembler.toModel(page, jnApplicationAssembler);
  }
}