package com.qdlc.api.organisation.domain;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.exception.InvalidOrganizationStatusException;
import com.qdlc.api.organisation.domain.enums.OrganizationStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Organization {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String name;

  private String description;

  @Column(nullable = false)
  private String city;

  @Column(nullable = false)
  private String contact;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @ManyToOne
  @JoinColumn(nullable = false)
  private User createdBy;

  @Enumerated(EnumType.STRING)
  @Builder.Default
  @Column(nullable = false, length = 20)
  private OrganizationStatus status = OrganizationStatus.PENDING;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public static Organization create(
      String name, String description, String city, String contact, User createdBy) {
    return Organization.builder()
        .name(name)
        .description(description)
        .city(city)
        .contact(contact)
        .createdBy(createdBy)
        .build();
  }

  public void approve() {
    if (status != OrganizationStatus.PENDING) {
      throw new InvalidOrganizationStatusException(id, status);
    }
    this.status = OrganizationStatus.ACTIVE;
  }

  public void reject() {
    if (status != OrganizationStatus.PENDING) {
      throw new InvalidOrganizationStatusException(id, status);
    }
    this.status = OrganizationStatus.REJECTED;
  }
}
