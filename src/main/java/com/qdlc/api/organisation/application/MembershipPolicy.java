package com.qdlc.api.organisation.application;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Authorization decisions for memberships. Answers "may this actor do X?" — the business rule,
 * decoupled from where it is enforced (the service) and from the security context (the actor is
 * passed in explicitly).
 */
@Component
@RequiredArgsConstructor
public class MembershipPolicy {
  private final MembershipRepository membershipRepository;

  public boolean isActive(Integer userId, Long orgId) {
    return membershipRepository.existsByUser_IdAndOrganization_IdAndStatus(
            userId, orgId, MembershipStatus.ACTIVE);
  }

  public boolean isActiveAdmin(Integer userId, Long orgId) {
    return membershipRepository.existsByUser_IdAndOrganization_IdAndStatusAndRoles_Role(
        userId, orgId, MembershipStatus.ACTIVE, OrganizationRole.ADMIN);
  }

  public boolean isActiveGm(Integer userId, Long orgId) {
    return membershipRepository.existsByUser_IdAndOrganization_IdAndStatusAndRoles_RoleIn(
        userId,
        orgId,
        MembershipStatus.ACTIVE,
        List.of(OrganizationRole.GAME_MASTER, OrganizationRole.ADMIN));
  }

  /** Listing an organization's memberships is reserved to its admins. */
  public boolean canListMemberships(User actor, Long orgId) {
    return isActiveAdmin(actor.getId(), orgId);
  }

  /** Approving a membership requires being an admin of its organization. */
  public boolean canApprove(User actor, Membership membership) {
    return isActiveAdmin(actor.getId(), membership.getOrganization().getId());
  }

  /** Revoking a membership requires being an admin of its organization. */
  public boolean canRevoke(User actor, Membership membership) {
    return isActiveAdmin(actor.getId(), membership.getOrganization().getId());
  }

  /** Cancelling a membership is reserved to its owner. */
  public boolean canCancel(User actor, Membership membership) {
    return membership.getUser().getId().equals(actor.getId());
  }
}
