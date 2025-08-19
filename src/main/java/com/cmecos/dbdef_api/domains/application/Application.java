package com.cmecos.dbdef_api.domains.application;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
 * Application entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "APPLICATION")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Application extends Audit {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SQ_APPLICATION")
  @SequenceGenerator(name = "SQ_APPLICATION", sequenceName = "SQ_APPLICATION", allocationSize = 1)
  @EqualsAndHashCode.Include
  private Long id;

  private String code;

  private String description;

  @OneToMany(mappedBy = "application")
  @ToString.Exclude
  @JsonIgnore
  private Set<Tabledb> tabledbs;

  @OneToMany(mappedBy = "application")
  @ToString.Exclude
  @JsonIgnore
  private Set<Columndb> columndbs;
}