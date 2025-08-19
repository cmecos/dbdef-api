package com.cmecos.dbdef_api.domains.source;

import org.springframework.stereotype.Service;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.language.Language;
import com.cmecos.dbdef_api.domains.language.LanguageRepository;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb.TabledbRepository;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.generators.LiquibaseGenerator;
import com.cmecos.dbdef_api.generators.SqlGenerator;
import com.cmecos.dbdef_api.utils.advice.Advice;

import lombok.RequiredArgsConstructor;

/**
 * Source Service implementation.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Service
@RequiredArgsConstructor
public class SourceServiceImpl implements SourceService {

  private final TabledbRepository tabledbRepository;
  private final LanguageRepository languageRepository;
  private final SqlGenerator sqlGenerator;
  private final LiquibaseGenerator liquibaseGenerator;

  /**
   * Get source code by application, tabledb and language code
   * 
   * @param tabledbId  tabledb id.
   * @param languageId language id.
   * @return DTO entity.
   */
  public SourceDTO getSourceCode(final Long tabledbId, final Long languageId) {

    // Validate application, tabledb and language
    Tabledb tabledb = getTabledb(tabledbId);
    Language language = getLanguage(languageId);
    // Get source code based on language
    String sourceCode = switch (language.getCode()) {
      case "JAVA" -> "";
      case "SQL" -> sqlGenerator.getSourceCode(tabledb);
      case "LIQUIBASE" -> liquibaseGenerator.getSourceCode(tabledb);
      default -> "";
    };

    return SourceDTO.builder()
        .tabledbId(tabledbId)
        .languageId(languageId)
        .sourceCode(sourceCode)
        .build();
  }

  private Tabledb getTabledb(final Long id) {
    return tabledbRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Tabledb.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

  private Language getLanguage(final Long id) {
    return languageRepository.findById(id).orElseThrow(
        () -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
            .addArgument(MsgConst.ENTITY, Language.class.getSimpleName())
            .addArgument("id", id.toString())));
  }

}
