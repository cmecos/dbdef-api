package com.cmecos.dbdef_api.domains.columndb;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.application.Application;
import com.cmecos.dbdef_api.domains.datatype.Datatype;

/**
 * Columndb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface ColumndbRepository extends JpaRepository<Columndb, Long> {

  // check unique code
  boolean existsByApplicationAndCode(Application application, String code);

  // check references
  boolean existsByApplication(Application application);
  boolean existsByDatatype(Datatype datatype);
}
