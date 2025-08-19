package com.cmecos.dbdef_api.domains.language;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Language Repository.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {

  // check unique code
  boolean existsByCode(String code);
}
