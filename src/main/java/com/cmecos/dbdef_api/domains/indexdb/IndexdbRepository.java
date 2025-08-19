package com.cmecos.dbdef_api.domains.indexdb;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.tabledb.Tabledb;

/**
 * Indexdb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface IndexdbRepository extends JpaRepository<Indexdb, Long> {

  // check unique code
  boolean existsByTabledbIdAndCode(Long tabledbId, String code);

  // check references
  boolean existsByTabledb(Tabledb tabledb);
}