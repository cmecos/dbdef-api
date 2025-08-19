package com.cmecos.dbdef_api.domains.application.jn;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * JnApplication Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface JnApplicationRepository extends JpaRepository<JnApplication, Long> {

  @Query("select j from JnApplication j where j.id = ?1")
  Page<JnApplication> findAllById(Long id, Pageable pageable);
}
