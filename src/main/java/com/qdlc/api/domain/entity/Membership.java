package com.qdlc.api.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Membership {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)
  @Builder.Default
  @Column(nullable = false, length = 20)
  private MembershipStatus status = MembershipStatus.PENDING;

  @ManyToOne()
  @JoinColumn(nullable = false)
  private User user;

  @ManyToOne
  @JoinColumn(nullable = false)
  private Organization organization;

  @OneToMany(mappedBy = "membership", cascade = CascadeType.ALL, orphanRemoval = true)
  @Builder.Default
  private Set<MembershipRole> roles = new HashSet<>();

  @Column(length = 500)
  private String statusReason;

  @ManyToOne(fetch = FetchType.LAZY)
  private User statusChangedBy;

  private LocalDateTime statusChangedAt;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  /** Grants a role to this membership, recording who granted it. */
  public void grantRole(OrganizationRole role, User grantedBy) {
    roles.add(MembershipRole.builder().membership(this).role(role).grantedBy(grantedBy).build());
  }
}
