package com.cmecos.dbdef_api.domains.foreingdb;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.foreingdb_columndb.ForeingdbColumndb;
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
 * Foreingdb entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "FOREINGDB")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Foreingdb extends Audit {
  
  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SQ_FOREINGDB")
  @SequenceGenerator(name="SQ_FOREINGDB", sequenceName="SQ_FOREINGDB", allocationSize=1)
  @EqualsAndHashCode.Include
  private Long id;

  @ManyToOne
  @JoinColumn(name = "TABLEDB_ID")
  private Tabledb tabledb;

  @ManyToOne
  @JoinColumn(name = "FK_TABLEDB_ID")
  private Tabledb fkTabledb;

  private String code;

  private String description;

  @OneToMany(mappedBy = "foreingdb")
  @ToString.Exclude
  @JsonIgnore
  private Set<ForeingdbColumndb> foreingdbColumndbs;
}
