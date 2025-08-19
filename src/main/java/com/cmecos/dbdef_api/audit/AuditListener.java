package com.cmecos.dbdef_api.audit;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.springframework.security.core.context.SecurityContextHolder;

import jakarta.persistence.PrePersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;

/**
 * AuditListener class that listens to entity lifecycle events
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
public class AuditListener {
  private static final String TEST_USER = "test";

  /**
   * Creates an audit entry before persisting the entity.
   * Sets createdAt, createdBy, updatedAt, updatedBy, and enabled fields.
   *
   * @param audit the audit entity to be created
   */
  @PrePersist
  public void create(Audit audit) {

    String username = SecurityContextHolder.getContext().getAuthentication() != null
        ? SecurityContextHolder.getContext().getAuthentication().getName()
        : TEST_USER;
    audit.setCreatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    audit.setCreatedBy(username);
    audit.setUpdatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    audit.setUpdatedBy(username);
    audit.setEnabled(true);
  }

  /**
   * Updates an audit entry before updating the entity.
   * Sets updatedAt and updatedBy fields.
   *
   * @param audit the audit entity to be updated
   */
  @PreUpdate
  public void update(Audit audit) {
    String username = SecurityContextHolder.getContext().getAuthentication() != null
        ? SecurityContextHolder.getContext().getAuthentication().getName()
        : TEST_USER;
    audit.setUpdatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    audit.setUpdatedBy(username);
  }

  /**
   * Deletes an audit entry before removing the entity.
   * Sets updatedAt, updatedBy, and enabled fields.
   *
   * @param audit the audit entity to be deleted
   */
  @PreRemove
  public void delete(Audit audit) {
    String username = SecurityContextHolder.getContext().getAuthentication() != null
        ? SecurityContextHolder.getContext().getAuthentication().getName()
        : TEST_USER;
    audit.setUpdatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    audit.setUpdatedBy(username);
    audit.setEnabled(false);
  }
}
