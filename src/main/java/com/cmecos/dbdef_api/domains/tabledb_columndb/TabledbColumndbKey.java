package com.cmecos.dbdef_api.domains.tabledb_columndb;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * TabledbColumndb Key.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TabledbColumndbKey implements Serializable {
  private Long tabledbId;
  private Long columndbId;
}
