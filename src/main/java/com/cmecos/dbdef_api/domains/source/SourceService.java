package com.cmecos.dbdef_api.domains.source;

/**
 * Source Service.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public interface SourceService {

  /**
   * Get source code by tabledb and language id
   * 
   * @param tabledbId  Id of tabledb entity
   * @param languageId Id of language entity
   * @return DTO entity.
   */
  SourceDTO getSourceCode(final Long tabledbId, final Long languageId);
}
