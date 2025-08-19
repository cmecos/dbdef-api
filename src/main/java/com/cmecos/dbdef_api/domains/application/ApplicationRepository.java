package com.cmecos.dbdef_api.domains.application;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Application Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

  // check unique code
  boolean existsByCode(String code);
}