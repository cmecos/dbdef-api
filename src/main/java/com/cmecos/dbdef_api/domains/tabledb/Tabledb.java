package com.cmecos.dbdef_api.domains.tabledb;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.application.Application;
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndb;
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
 * Tabledb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "TABLEDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tabledb extends Audit {

  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SQ_TABLEDB")
  @SequenceGenerator(name="SQ_TABLEDB", sequenceName="SQ_TABLEDB", allocationSize=1)
  @EqualsAndHashCode.Include
  private Long id;

  @ManyToOne
  @JoinColumn(name = "APPLICATION_ID")
  private Application application;

  private String code;

  private String description;

  private boolean journal;

  @OneToMany(mappedBy = "tabledb")
  @ToString.Exclude
  @JsonIgnore
  private Set<TabledbColumndb> tabledbColumndbs;

  @OneToMany(mappedBy = "tabledb")
  @ToString.Exclude
  @JsonIgnore
  private Set<Foreingdb> foreingdbs;

  @OneToMany(mappedBy = "tabledb")
  @ToString.Exclude
  @JsonIgnore
  private Set<Indexdb> indexdbs;
}