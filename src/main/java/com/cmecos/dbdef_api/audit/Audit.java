package com.cmecos.dbdef_api.audit;

import java.time.LocalDateTime;

import jakarta.persistence.MappedSuperclass;
import lombok.Data;

/**
 * Audit entity class that contains common audit fields.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@MappedSuperclass
@Data
public class Audit {
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String createdBy;
  private String updatedBy;
  private boolean enabled;
}
