package com.cmecos.dbdef_api.domains.language_datatype;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cmecos.dbdef_api.domains.datatype.Datatype;
import com.cmecos.dbdef_api.domains.language.Language;

/**
 * LanguageDatatype Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface LanguageDatatypeRepository extends JpaRepository<LanguageDatatype, LanguageDatatypeKey> {

  @Query("select s from LanguageDatatype s where s.language.id = ?1 and s.datatype.id = ?2")
  Optional<LanguageDatatype> findById(Long languageId, Long datatypeId);

  // check references
  boolean existsByLanguage(Language language);
  boolean existsByDatatype(Datatype datatype);
}
