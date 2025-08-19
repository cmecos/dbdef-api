package com.cmecos.dbdef_api.domains.indexdb_columndb;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * IndexdbColumndb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "INDEXDB_COLUMNDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IndexdbColumndb extends Audit {

  @EmbeddedId
  @EqualsAndHashCode.Include
  private IndexdbColumndbKey id;

  @ManyToOne
  @MapsId("indexdbId")
  @JoinColumn(name = "INDEXDB_ID")
  private Indexdb indexdb;

  @ManyToOne
  @MapsId("tabledbId")
  @JoinColumn(name = "TABLEDB_ID")
  private Tabledb tabledb;

  @ManyToOne
  @MapsId("columndbId")
  @JoinColumn(name = "COLUMNDB_ID")
  private Columndb columndb;

  private Integer position;
}
