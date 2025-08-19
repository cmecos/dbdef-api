package com.cmecos.dbdef_api.domains.language_datatype;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * LanguageDatatype Key.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LanguageDatatypeKey implements Serializable {
  private Long languageId;
  private Long datatypeId;
}