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
 * Liquibase Generator.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Component
@SuppressWarnings("java:S1192")
public class LiquibaseGenerator {

  /**
   * Get Liquibase source code for a given tabledb.
   * 
   * @param tabledb The tabledb entity.
   * @return The SQL source code as a string.
   */
  public String getSourceCode(final Tabledb tabledb) {
    return 
      getHeader() +
      getSequence(tabledb) +
      getJnSequence(tabledb) +
      getTable(tabledb) +
      getJnTable(tabledb) +
      getForeingKey(tabledb) +
      getIndex(tabledb) + 
      getFooter();
  }

  /**
   * Get the XML header for Liquibase changelog.
   * 
   * @return
   */
  private String getHeader() {
    StringBuilder sb = new StringBuilder();
    sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\" ?>\n")
      .append("<databaseChangeLog\n")
      .append("  xmlns=\"http://www.liquibase.org/xml/ns/dbchangelog\"\n")
      .append("  xmlns:ext=\"http://www.liquibase.org/xml/ns/dbchangelog-ext\"\n")
      .append("  xmlns:pro=\"http://www.liquibase.org/xml/ns/pro\"\n")
      .append("  xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n")
      .append("  xsi:schemaLocation=\"http://www.liquibase.org/xml/ns/dbchangelog-ext http://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-ext.xsd\n")
      .append("    http://www.liquibase.org/xml/ns/pro http://www.liquibase.org/xml/ns/pro/liquibase-pro-latest.xsd\n")
      .append("    http://www.liquibase.org/xml/ns/dbchangelog http://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-latest.xsd\">\n");

    return sb.toString();
  }

  /**
   * Get the XML footer for Liquibase changelog.
   * 
   * @return
   */
  private String getFooter() {
    StringBuilder sb = new StringBuilder();
    sb.append("</databaseChangeLog>");
    return sb.toString();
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
      sb.append("  <changeSet author=\"CMS\" id=\"").append("SQ_").append(tabledb.getCode()).append("\">\n")
        .append("    <createSequence sequenceName=\"SQ_").append(tabledb.getCode())
        .append(" minValue=\"1\" maxValue=\"999999999999999999\" startValue=\"1\" cacheSize=\"0\" />\n");
      sb.append("  </changeSet>\n");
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
      sb.append("  <changeSet author=\"CMS\" id=\"").append("SQ_JN_").append(tabledb.getCode()).append("\">\n")
          .append("    <createSequence sequenceName=\"SQ_JN_").append(tabledb.getCode())
          .append(" minValue=\"1\" maxValue=\"999999999999999999\" startValue=\"1\" cacheSize=\"0\" />\n");
      sb.append("  </changeSet>\n");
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
    sb.append("  <changeSet author=\"CMS\" id=\"").append(tabledb.getCode()).append("\">\n")
      .append("    <createTable tableName=\"").append(tabledb.getCode()).append("\">\n");
    // columns
    List<TabledbColumndb> tabledbColumndbs = tabledb.getTabledbColumndbs().stream()
        .sorted(Comparator.comparing(TabledbColumndb::getPosition))
        .toList();
    for (TabledbColumndb tabledbColumndb : tabledbColumndbs) {
      // add column name
      Columndb columndb = tabledbColumndb.getColumndb();
      sb.append("      <column name=\"").append(columndb.getCode()).append("\" type=\"");
      // add data type
      LanguageDatatype languageDatatype = columndb.getDatatype().getLanguageDatatypes()
          .stream()
          .filter(ld -> ld.getLanguage().getCode().equals("LIQUIBASE"))
          .findFirst()
          .orElseThrow(() -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
              .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
              .addArgument("language", "LIQUIBASE")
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
        sb.append("\" defaultValueComputed=\"").append(tabledbColumndb.getDefaultValue());
      }
      sb.append("\">\n");
      // add mandatory constraint
      sb.append("        <constraints nullable=\"");
      if (tabledbColumndb.isMandatory()) {
        sb.append("false\"");
      } else {
        sb.append("true\"");
      }
      // add primary key constraint
      if (tabledbColumndb.isPrimaryKey()) {
        sb.append(" primaryKey=\"true\" primaryKeyName=\"PK_").append(tabledb.getCode()).append("\"");
      }
      sb.append(" />\n");
      sb.append("      </column>\n");
    }
    sb.append("    </createTable>\n");
    sb.append("  </changeSet>\n");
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
    sb.append("  <changeSet author=\"CMS\" id=\"").append("JN_").append(tabledb.getCode()).append("\">\n")
        .append("    <createTable tableName=\"").append(tabledb.getCode()).append("\">\n");
    // JN columns
    sb.append("      <column name=\"JN_ID\" type=\"NUMBER\">\n")
      .append("        <constraints nullable=\"false\" primaryKey=\"true\" primaryKeyName=\"PK_JN_")
      .append(tabledb.getCode()).append("\" />\n")
      .append("      </column>\n");
    sb.append("      <column name=\"JN_OPERATION\" type=\"VARCHAR2(1)\">\n")
      .append("        <constraints nullable=\"false\" />\n")
      .append("      </column>\n");
    sb.append("      <column defaultValueComputed=\"CURRENT_TIMESTAMP\" name=\"JN_TIMESTAMP\" type=\"DATETIME\">\n")
      .append("        <constraints nullable=\"false\" />\n")
      .append("      </column>\n");
    sb.append("      <column defaultValueComputed=\"CURRENT_USER\" name=\"JN_USER\" type=\"VARCHAR2(64)\">\n")
      .append("        <constraints nullable=\"false\" />\n")
      .append("      </column>\n");
    // columns
    List<TabledbColumndb> tabledbColumndbs = tabledb.getTabledbColumndbs().stream()
        .sorted(Comparator.comparing(TabledbColumndb::getPosition))
        .toList();
    for (TabledbColumndb tabledbColumndb : tabledbColumndbs) {
      // add column name
      Columndb columndb = tabledbColumndb.getColumndb();
      sb.append("      <column name=\"").append(columndb.getCode()).append("\" type=\"");
      // add data type
      LanguageDatatype languageDatatype = columndb.getDatatype().getLanguageDatatypes()
          .stream()
          .filter(ld -> ld.getLanguage().getCode().equals("LIQUIBASE"))
          .findFirst()
          .orElseThrow(() -> new NotFoundServiceException(Advice.error("404", ErrConst.NOT_FOUND)
              .addArgument(MsgConst.ENTITY, LanguageDatatype.class.getSimpleName())
              .addArgument("language", "LIQUIBASE")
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
        sb.append("\" defaultValueComputed=\"").append(tabledbColumndb.getDefaultValue());
      }
      sb.append("\">\n");
      // add mandatory constraint
      sb.append("        <constraints nullable=\"");
      if (tabledbColumndb.isMandatory()) {
        sb.append("false\"");
      } else {
        sb.append("true\"");
      }
      // add primary key constraint
      if (tabledbColumndb.isPrimaryKey()) {
        sb.append(" primaryKey=\"true\" primaryKeyName=\"PK_").append(tabledb.getCode()).append("\"");
      }
      sb.append(" />\n");
      sb.append("      </column>\n");
    }
    sb.append("    </createTable>\n");
    sb.append("  </changeSet>\n");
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
      sb.append("  <changeSet author=\"CMS\" id=\"").append(foreingdb.getCode()).append("\">\n")
        .append("    <addForeignKeyConstraint constraintName=\"").append(foreingdb.getCode())
        .append("\" baseTableName=\"").append(foreingdb.getTabledb().getCode())
        .append("\" baseColumnNames=\"").append(fk)
        .append("\" referencedTableName=\"").append(foreingdb.getFkTabledb().getCode())
        .append("\" referencedColumnNames=\"").append(rf).append("\"\n")
        .append("      validate=\"true\"\n")
        .append("      deferrable=\"false\"\n")
        .append("      initiallyDeferred=\"false\"\n")
        .append("      onDelete=\"RESTRICT\"\n")
        .append("      onUpdate=\"RESTRICT\"/>\n")
        .append("  </changeSet>\n");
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
      sb.append("  <changeSet author=\"CMS\" id=\"").append(indexdb.getCode()).append("\">\n");
      sb.append("    <createIndex indexName=\"").append(indexdb.getCode())
        .append("\" tableName=\"").append(tabledb.getCode());
      if (indexdb.isUniqueIndex()) {
        sb.append("\" unique=\"true\">\n");
      } else {
        sb.append("\">\n");
      }
      // add columns to index
      List<IndexdbColumndb> indexdbColumndbs = indexdb.getIndexdbColumndbs().stream()
          .sorted(Comparator.comparing(IndexdbColumndb::getPosition))
          .toList();
      for (IndexdbColumndb indexdbColumndb : indexdbColumndbs) {
        sb.append("      <column name=\"").append(indexdbColumndb.getColumndb().getCode()).append("\" />\n");
      }
      sb.append("    </createIndex>\n")
        .append("  </changeSet>\n");
    }
    return sb.toString();
  }
}