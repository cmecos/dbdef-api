package com.cmecos.dbdef_api.domains.tabledb_columndb;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;

/**
 * TabledbColumndb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface TabledbColumndbRepository extends JpaRepository<TabledbColumndb, TabledbColumndbKey> {

  @Query("select t from TabledbColumndb t where t.tabledb.id = ?1 and t.columndb.id = ?2")
  Optional<TabledbColumndb> findById(Long tabledbId, Long columndbId);

  // check unique index/position
  boolean existsByTabledbIdAndPosition(Long tabledbId, Integer position);

  // check references
  boolean existsByTabledb(Tabledb tabledb);
  boolean existsByColumndb(Columndb columndb);
}