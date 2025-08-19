package com.cmecos.dbdef_api.domains.language;

import java.util.Set;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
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
 * Language entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "LANGUAGE")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true) 
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Language extends Audit {

  @Id
  @GeneratedValue(strategy=GenerationType.SEQUENCE, generator="SQ_LANGUAGE")
  @SequenceGenerator(name="SQ_LANGUAGE", sequenceName="SQ_LANGUAGE", allocationSize=1)
  @EqualsAndHashCode.Include
  private Long id;

  private String code;

  private String description;

  @OneToMany(mappedBy = "language")
  @ToString.Exclude
  @JsonIgnore
  private Set<LanguageDatatype> languageDatatypes;
}