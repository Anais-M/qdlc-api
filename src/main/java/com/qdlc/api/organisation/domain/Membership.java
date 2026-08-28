package com.qdlc.api.organisation.domain;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.exception.InvalidMembershipStatusException;
import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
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

  /** Creates a pending membership request, granting the baseline {@code MEMBER} role. */
  public static Membership request(User user, Organization organization) {
    Membership membership = Membership.builder().user(user).organization(organization).build();
    membership.grantRole(OrganizationRole.MEMBER, null);
    return membership;
  }

  public boolean isActiveOrPending() {
    return status == MembershipStatus.PENDING || status == MembershipStatus.ACTIVE;
  }

  /** Re-opens a REVOKED/CANCELLED membership as a fresh PENDING request. */
  public void reopen() {
    this.status = MembershipStatus.PENDING;
    this.statusReason = null;
    this.statusChangedBy = null;
    this.statusChangedAt = null;
    this.roles.clear();
    grantRole(OrganizationRole.MEMBER, null);
  }

  /** Approves a pending request: PENDING -> ACTIVE. */
  public void approve(User by) {
    requireStatus(MembershipStatus.PENDING);
    changeStatus(MembershipStatus.ACTIVE, null, by);
  }

  /** Rejects a pending request (the user never became a member). */
  public void reject(User by) {
    requireStatus(MembershipStatus.PENDING);
    changeStatus(MembershipStatus.REJECTED, null, by);
  }

  /** Revokes an active membership (removes an existing member). */
  public void revoke(String reason, User by) {
    requireStatus(MembershipStatus.ACTIVE);
    changeStatus(MembershipStatus.REVOKED, reason, by);
  }

  /** The member cancels their own membership. */
  public void cancel(User by) {
    if (!isActiveOrPending()) {
      throw new InvalidMembershipStatusException(id, status);
    }
    changeStatus(MembershipStatus.CANCELLED, null, by);
  }

  private void requireStatus(MembershipStatus expected) {
    if (status != expected) {
      throw new InvalidMembershipStatusException(id, status);
    }
  }

  private void changeStatus(MembershipStatus newStatus, String reason, User by) {
    this.status = newStatus;
    this.statusReason = reason;
    this.statusChangedBy = by;
    this.statusChangedAt = LocalDateTime.now();
  }

  public static Membership founder(User createdBy, Organization organization) {
    Membership membership =
        Membership.builder()
            .user(createdBy)
            .organization(organization)
            .status(MembershipStatus.ACTIVE)
            .build();
    membership.grantRole(OrganizationRole.ADMIN, null);
    return membership;
  }
}
