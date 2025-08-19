package com.cmecos.dbdef_api.domains.tabledb_columndb;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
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
 * TabledbColumndb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "TABLEDB_COLUMNDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TabledbColumndb extends Audit {

  @EmbeddedId
  @EqualsAndHashCode.Include
  private TabledbColumndbKey id;

  @ManyToOne
  @MapsId("tabledbId")
  @JoinColumn(name = "TABLEDB_ID")
  private Tabledb tabledb;

  @ManyToOne
  @MapsId("columndbId")
  @JoinColumn(name = "COLUMNDB_ID")
  private Columndb columndb;

  private Integer position;

  private boolean primaryKey;

  private boolean mandatory;

  private boolean incremental;

  private String defaultValue;

  private String validValue;
}
