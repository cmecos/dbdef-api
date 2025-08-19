package com.cmecos.dbdef_api.domains.datatype;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatype;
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
 * Datatype entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "DATATYPE")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true) 
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Datatype extends Audit {

  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SQ_DATATYPE")
  @SequenceGenerator(name="SQ_DATATYPE", sequenceName="SQ_DATATYPE", allocationSize=1)
  @EqualsAndHashCode.Include
  private Long id;

  private String code;

  private String description;

  private String prefix;

  private Integer dataLength;

  @OneToMany(mappedBy = "datatype")
  @ToString.Exclude
  @JsonIgnore
  private Set<Columndb> columndbs;

  @OneToMany(mappedBy = "datatype")
  @ToString.Exclude
  @JsonIgnore
  private Set<LanguageDatatype> languageDatatypes;
}