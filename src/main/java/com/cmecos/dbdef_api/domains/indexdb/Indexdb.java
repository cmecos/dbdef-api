package com.cmecos.dbdef_api.domains.indexdb;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Indexdb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "INDEXDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Indexdb extends Audit {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SQ_INDEXDB")
  @SequenceGenerator(name = "SQ_INDEXDB", sequenceName = "SQ_INDEXDB", allocationSize = 1)
  @EqualsAndHashCode.Include
  private Long id;

  @ManyToOne
  @JoinColumn(name = "TABLEDB_ID")
  private Tabledb tabledb;

  private String code;

  private String description;

  private boolean uniqueIndex;

  @OneToMany(mappedBy = "indexdb")
  @ToString.Exclude
  @JsonIgnore
  private Set<IndexdbColumndb> indexdbColumndbs;
}
