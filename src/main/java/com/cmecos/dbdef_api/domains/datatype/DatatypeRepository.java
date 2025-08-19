package com.cmecos.dbdef_api.domains.datatype;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Datatype Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface DatatypeRepository extends JpaRepository<Datatype, Long> {
  
  //check unique code
  boolean existsByCode(String code);
}
