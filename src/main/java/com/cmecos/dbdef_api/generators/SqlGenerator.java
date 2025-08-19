package com.cmecos.dbdef_api.generators;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Component;

import com.cmecos.dbdef_api.constants.ErrConst;
import com.cmecos.dbdef_api.constants.MsgConst;
import com.cmecos.dbdef_api.domains.columndb.Columndb;
import com.cmecos.dbdef_api.domains.foreingdb.Foreingdb;
import com.cmecos.dbdef_api.domains.foreingdb_columndb.ForeingdbColumndb;
import com.cmecos.dbdef_api.domains.indexdb.Indexdb;
import com.cmecos.dbdef_api.domains.indexdb_columndb.IndexdbColumndb;
import com.cmecos.dbdef_api.domains.language_datatype.LanguageDatatype;
import com.cmecos.dbdef_api.domains.tabledb.Tabledb;
import com.cmecos.dbdef_api.domains.tabledb_columndb.TabledbColumndb;
import com.cmecos.dbdef_api.exceptions.NotFoundServiceException;
import com.cmecos.dbdef_api.utils.advice.Advice;

/**
 * Sql Generator.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
public class SqlGenerator {

  /**
   * Get SQL source code for a given tabledb.
   * 
   * @param tabledb The tabledb entity.
   * @return The SQL source code as a string.
   */
  public String getSourceCode(final Tabledb tabledb) {
    return 
        getSequence(tabledb) +
        getJnSequence(tabledb) +
        getTable(tabledb) +
        getJnTable(tabledb) +
        getPrimaryKey(tabledb) +
        getJnPrimaryKey(tabledb) +
        getForeingKey(tabledb) +
        getIndex(tabledb);
  }

  /**
   * Get the sequence creation statement for a given tabledb.
   * 
   * @param tabledb
   * @return
   */
  private String getSequence(final Tabledb tabledb) {
    StringBuilder sb = new StringBuilder();
    boolean createSequence = false;
    for (TabledbColumndb tabledbColumndb : tabledb.getTabledbColumndbs()) {
      if (tabledbColumndb.isIncremental()) {
        createSequence = true;
        break;
      }
    }
    // create sequence if needed
    if (createSequence) {
      sb.append("-- SEQUENCE\n");
      sb.append("CREATE SEQUENCE SQ_").append(tabledb.getCode()).append(";\n");
    }
    return sb.toString();
  }
  
  /**
   * Get the sequence creation statement for a given tabledb journal.
   * 
   * @param tabledb
   * @return
   */
  private String getJnSequence(final Tabledb tabledb) {
    if (!tabledb.isJournal()) {
      return "";
    }
    StringBuilder sb = new StringBuilder();
    boolean createSequence = false;
    for (TabledbColumndb tabledbColumndb : tabledb.getTabledbColumndbs()) {
      if (tabledbColumndb.isIncremental()) {
        createSequence = true;
        break;
      }
    }
    // create sequence if needed
    if (createSequence) {
      sb.append("-- JN SEQUENCE\n");
      sb.append("CREATE SEQUENCE SQ_JN_").append(tabledb.getCode()).append(";\n");
    }
    return sb.toString();
  }

  /**
   * Get the CREATE TABLE statement for a given tabledb.
   * 
   * @param tabledb
   * @return
   */
  private String getTable(final Tabledb tabledb) {
    StringBuilder sb = new StringBuilder();
    sb.append("-- TABLE\n");
    sb.append("CREATE TABLE ").append(tabledb.getCode()).append(" (\n");
    // columns
    List<TabledbColumndb> tabledbColumndbs = tabledb.getTabledbColumndbs().stream()
        .sorted(Comparator.comparing(TabledbColumndb::getPosition))
        .toList();
    for (TabledbColumndb tabledbColumndb : tabledbColumndbs) {
      // add column name
      Columndb columndb = tabledbColumndb.getColumndb();
      sb.append(columndb.getCode()).append(" ");
      // add data type
      LanguageDatatype languageDatatype = columndb.getDatatype().getLanguageDatatypes()
          .stream()
          .filter(ld -> ld.getLanguage().getCode().equals("SQL"))
          .findFirst()
          .orElseThrow(() -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
              .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
              .addArgument("language", "SQL")
              .addArgument("datatype", columndb.getDatatype().getCode())));
      sb.append(languageDatatype.getType());
      // add data length and precision if applicable
      if (columndb.getDataLength() != null) {
        sb.append("(").append(columndb.getDataLength());
        if (columndb.getDataPrecision() != null) {
          sb.append(", ").append(columndb.getDataPrecision());
        }
        sb.append(")");
      }
      // add default value
      if (tabledbColumndb.getDefaultValue() != null) {
        sb.append(" DEFAULT ").append(tabledbColumndb.getDefaultValue());
      }
      // add mandatory constraint
      if (tabledbColumndb.isMandatory()) {
        sb.append(" NOT NULL");
      } else {
        sb.append(" NULL");
      }
      sb.append(",\n");
    }
    // remove last comma and newline
    if (!sb.isEmpty()) {
      sb.setLength(sb.length() - 2);
    }
    sb.append("\n);\n");
    return sb.toString();
  }
  
  /**
   * Get the CREATE TABLE statement for a given tabledb journal.
   * 
   * @param tabledb
   * @return
   */
  private String getJnTable(final Tabledb tabledb) {
    if (!tabledb.isJournal()) {
      return "";
    }
    StringBuilder sb = new StringBuilder();
    sb.append("-- JN TABLE\n");
    sb.append("CREATE TABLE JN_").append(tabledb.getCode()).append(" (\n");
    // JN columns
    sb.append("JN_ID NUMBER NOT NULL,\n");
    sb.append("JN_OPERATION VARCHAR2(1) NOT NULL,\n");
    sb.append("JN_TIMESTAMP DATETIME DEFAULT SYSDATE NOT NULL,\n");
    sb.append("JN_USER VARCHAR2(64) DEFAULT USER NOT NULL,\n");
    // columns
    List<TabledbColumndb> tabledbColumndbs = tabledb.getTabledbColumndbs().stream()
        .sorted(Comparator.comparing(TabledbColumndb::getPosition))
        .toList();
    for (TabledbColumndb tabledbColumndb : tabledbColumndbs) {
      // add column name
      Columndb columndb = tabledbColumndb.getColumndb();
      sb.append(columndb.getCode()).append(" ");
      // add data type
      LanguageDatatype languageDatatype = columndb.getDatatype().getLanguageDatatypes()
          .stream()
          .filter(ld -> ld.getLanguage().getCode().equals("SQL"))
          .findFirst()
          .orElseThrow(() -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
              .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
              .addArgument("language", "SQL")
              .addArgument("datatype", columndb.getDatatype().getCode())));
      sb.append(languageDatatype.getType());
      // add data length and precision if applicable
      if (columndb.getDataLength() != null) {
        sb.append("(").append(columndb.getDataLength());
        if (columndb.getDataPrecision() != null) {
          sb.append(", ").append(columndb.getDataPrecision());
        }
        sb.append(")");
      }
      // add default value
      if (tabledbColumndb.getDefaultValue() != null) {
        sb.append(" DEFAULT ").append(tabledbColumndb.getDefaultValue());
      }
      // add mandatory constraint
      if (tabledbColumndb.isMandatory()) {
        sb.append(" NOT NULL");
      } else {
        sb.append(" NULL");
      }
      sb.append(",\n");
    }
    // remove last comma and newline
    if (!sb.isEmpty()) {
      sb.setLength(sb.length() - 2);
    }
    sb.append("\n);\n");
    return sb.toString();
  }

  /**
   * Get the primary key constraint statement for a given tabledb.
   * 
   * @param tabledb
   * @return
   */
  private String getPrimaryKey(final Tabledb tabledb) {
    StringBuilder sb = new StringBuilder();
    StringBuilder pk = new StringBuilder();

    // columns
    List<TabledbColumndb> tabledbColumndbs = tabledb.getTabledbColumndbs().stream()
        .sorted(Comparator.comparing(TabledbColumndb::getPosition))
        .toList();
    for (TabledbColumndb tabledbColumndb : tabledbColumndbs) {
      if (tabledbColumndb.isPrimaryKey()) {
        pk.append(tabledbColumndb.getColumndb().getCode()).append(", ");
      }
    }
    // remove last comma and space from primary key
    if (!pk.isEmpty()) {
      pk.setLength(pk.length() - 2);
    }
    // primary key constraint
    sb.append("-- PRIMARY KEY\n");
    sb.append("ALTER TABLE ").append(tabledb.getCode())
      .append(" ADD CONSTRAINT PK_").append(tabledb.getCode())
      .append(" PRIMARY KEY (").append(pk).append(");\n");
    return sb.toString();
  }

  /**
   * Get the primary key constraint statement for a given tabledb journal.
   * 
   * @param tabledb
   * @return
   */
  private String getJnPrimaryKey(final Tabledb tabledb) {
    if (!tabledb.isJournal()) {
      return "";
    }
  
    StringBuilder sb = new StringBuilder();

    // primary key constraint
    sb.append("-- JN PRIMARY KEY\n");
    sb.append("ALTER TABLE JN_").append(tabledb.getCode())
        .append(" ADD CONSTRAINT PK_JN_").append(tabledb.getCode())
        .append(" PRIMARY KEY (JN_ID);\n");
    return sb.toString();
  }

  /**
   * Get the foreign key constraints for a given tabledb.
   * 
   * @param tabledb
   * @return
   */
  private String getForeingKey(final Tabledb tabledb) {
    StringBuilder sb = new StringBuilder();
    List<Foreingdb> foreingdbs = tabledb.getForeingdbs().stream()
        .sorted(Comparator.comparing(Foreingdb::getCode))
        .toList();
    for (Foreingdb foreingdb : foreingdbs) {
      StringBuilder fk = new StringBuilder();
      StringBuilder rf = new StringBuilder();
      sb.append("-- FOREIGN KEY\n");
      sb.append("ALTER TABLE ").append(tabledb.getCode())
        .append(" ADD CONSTRAINT ").append(foreingdb.getCode())
        .append(" FOREIGN KEY (");
      // add columns to foreign key
      List<ForeingdbColumndb> foreingdbColumndbs = foreingdb.getForeingdbColumndbs().stream()
          .sorted(Comparator.comparing(ForeingdbColumndb::getPosition))
          .toList();
      for (ForeingdbColumndb foreingdbColumndb : foreingdbColumndbs) {
        fk.append(foreingdbColumndb.getColumndb().getCode()).append(",");
        rf.append(foreingdbColumndb.getFkColumndb().getCode()).append(",");
      }
      // remove last comma
      if (!fk.isEmpty()) {
        fk.setLength(fk.length() - 1);
      }
      if (!rf.isEmpty()) {
        rf.setLength(rf.length() - 1);
      }
      sb.append(fk).append(") REFERENCES ")
        .append(foreingdb.getFkTabledb().getCode()).append(" (")
        .append(rf).append(");\n");
    }
    return sb.toString();
  }

  /**
   * Get the index creation statements for a given tabledb.
   * 
   * @param tabledb
   * @return
   */
  private String getIndex(final Tabledb tabledb) {
    StringBuilder sb = new StringBuilder();
    List<Indexdb> indexdbs = tabledb.getIndexdbs().stream()
        .sorted(Comparator.comparing(Indexdb::getCode))
        .toList();
    for (Indexdb indexdb : indexdbs) {
      sb.append("-- INDEX\n");
      if (indexdb.isUniqueIndex()) {
        sb.append("CREATE UNIQUE INDEX ");
      } else {
        sb.append("CREATE INDEX ");
      }
      sb.append(indexdb.getCode()).append(" ON ")
        .append(tabledb.getCode()).append(" (");
      // add columns to index
      List<IndexdbColumndb> indexdbColumndbs = indexdb.getIndexdbColumndbs().stream()
          .sorted(Comparator.comparing(IndexdbColumndb::getPosition))
          .toList();
      for (IndexdbColumndb indexdbColumndb : indexdbColumndbs) {
        sb.append(indexdbColumndb.getColumndb().getCode()).append(",");
      }
      // remove last comma
      if (!sb.isEmpty()) {
        sb.setLength(sb.length() - 1);
      }
      sb.append(");\n");
    }
    return sb.toString();
  }
}
