package com.cmecos.dbdef_api.domains.columndb;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.application.Application;
import com.cmecos.dbdef_api.domains.datatype.Datatype;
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
 * Columndb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "COLUMNDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true) 
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Columndb extends Audit {

  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SQ_COLUMNDB")
  @SequenceGenerator(name="SQ_COLUMNDB", sequenceName="SQ_COLUMNDB", allocationSize=1)
  @EqualsAndHashCode.Include
  private Long id;

  @ManyToOne
  @JoinColumn(name = "APPLICATION_ID")
  private Application application;

  private String code;

  private String description;

  @ManyToOne
  @JoinColumn(name = "DATATYPE_ID")
  private Datatype datatype;

  private Integer dataLength;

  private Integer dataPrecision;

  private boolean mandatory;

  private boolean incremental;

  private String defaultValue;

  private String validValue;
  
  private Integer position;

  @OneToMany(mappedBy = "columndb")
  @ToString.Exclude
  @JsonIgnore
  private Set<TabledbColumndb> tabledbColumndbs;
}