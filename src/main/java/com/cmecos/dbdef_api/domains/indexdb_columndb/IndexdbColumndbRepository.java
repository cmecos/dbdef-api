package com.cmecos.dbdef_api.domains.indexdb_columndb;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;

/**
 * IndexdbColumndb Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface IndexdbColumndbRepository extends JpaRepository<IndexdbColumndb, IndexdbColumndbKey> {

  @Query("select i from IndexdbColumndb i where i.tabledb.application.id = ?1 and i.columndb.application.id = ?1")
  Page<IndexdbColumndb> findAll(Long applicationId, Pageable pageable);

  @Query("select i from IndexdbColumndb i where i.indexdb.id = ?1 and i.tabledb.id = ?2 and i.columndb.id = ?3")
  Optional<IndexdbColumndb> findById(Long indexdbId, Long tabledbId, Long columndbId);

  // check unique index/position
  boolean existsByIndexdbIdAndPosition(Long indexdbId, Integer position);

  // check references
  boolean existsByIndexdb(Indexdb indexdb);
  boolean existsByTabledbAndColumndb(Tabledb tabledb, Columndb columndb);
}