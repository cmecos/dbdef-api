package com.cmecos.dbdef_api.domains.tabledb;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.application.Application;

/**
 * Tabledb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface TabledbRepository extends JpaRepository<Tabledb, Long> {

  // check unique code
  boolean existsByApplicationAndCode(Application application, String code);

  // check references
  boolean existsByApplication(Application application);
}
