package com.cmecos.dbdef_api.domains.foreingdb_columndb;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * IndexdbColumndb Key.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ForeingdbColumndbKey implements Serializable {
  private Long foreingdbId;
  private Long tabledbId;
  private Long columndbId;
}
