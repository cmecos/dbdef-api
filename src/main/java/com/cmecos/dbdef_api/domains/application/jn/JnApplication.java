package com.cmecos.dbdef_api.domains.application.jn;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * JnApplication entity.
 * 
 * @author CMS.
 * @version 0.0.1 Created.
 */
@Entity
@Table(name = "JN_APPLICATION")
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JnApplication {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SQ_JN_APPLICATION")
  @SequenceGenerator(name = "SQ_JN_APPLICATION", sequenceName = "SQ_JN_APPLICATION", allocationSize = 1)
  @EqualsAndHashCode.Include
  private Long jnId;
  private String jnOperation;
  private LocalDateTime jnTimestamp;
  private String jnUser;

  private Long id;
  private String code;
  private String description;

  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String createdBy;
  private String updatedBy;
  private boolean enabled;
}