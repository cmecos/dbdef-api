package com.cmecos.dbdef_api.domains.language_datatype;

import com.cmecos.dbdef_api.audit.Audit;
import com.cmecos.dbdef_api.audit.AuditListener;
import com.cmecos.dbdef_api.domains.datatype.Datatype;
import com.cmecos.dbdef_api.domains.language.Language;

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
 * LanguageDatatype entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "LANGUAGE_DATATYPE")
@EntityListeners(AuditListener.class)
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LanguageDatatype extends Audit {

  @EmbeddedId
  @EqualsAndHashCode.Include
  private LanguageDatatypeKey id;

  @ManyToOne
  @MapsId("languageId")
  @JoinColumn(name = "LANGUAGE_ID")
  private Language language;

  @ManyToOne
  @MapsId("datatypeId")
  @JoinColumn(name = "DATATYPE_ID")
  private Datatype datatype;

  private String type;
}