package com.cmecos.dbdef_api.domains.foreingdb_columndb;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;

/**
 * ForeingdbColumndb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface ForeingdbColumndbRepository extends JpaRepository<ForeingdbColumndb, ForeingdbColumndbKey> {

  @Query("select f from ForeingdbColumndb f where f.foreingdb.id = ?1 and f.tabledb.id = ?2 and f.columndb.id = ?3")
  Optional<ForeingdbColumndb> findById(Long foreingdbId, Long tabledbId, Long columndbId);

  // check unique index/position
  boolean existsByForeingdbIdAndPosition(Long foreingdbId, Integer position);

  // check references
  boolean existsByForeingdb(Foreingdb foreingdb);

  boolean existsByTabledbAndColumndb(Tabledb tabledb, Columndb columndb);
}