package com.qdlc.api.organisation.application;

import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.MembershipStatus;
import com.qdlc.api.organisation.domain.OrganizationRole;
import com.qdlc.api.shared.security.AuthUtils;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("membershipPolicy")
@RequiredArgsConstructor
public class MembershipPolicy {
  private final MembershipRepository membershipRepository;
  private final AuthUtils authUtils;

  public boolean isAdminOf(Long orgId) {
    return isActiveAdmin(authUtils.getCurrentUser().getId(), orgId);
  }

  private boolean isActiveAdmin(Integer userId, Long orgId) {
    return membershipRepository.existsByUser_IdAndOrganization_IdAndStatusAndRoles_Role(
        userId, orgId, MembershipStatus.ACTIVE, OrganizationRole.ADMIN);
  }

  public boolean isActiveGm(Integer userId, Long orgId) {
    return membershipRepository.existsByUser_IdAndOrganization_IdAndStatusAndRolesIn_Role(
        userId,
        orgId,
        MembershipStatus.ACTIVE,
        List.of(OrganizationRole.GAME_MASTER, OrganizationRole.ADMIN));
  }

  public boolean canApprove(Long membershipId) {
    Membership m = membershipRepository.getByIdOrThrow(membershipId);
    return isActiveAdmin(authUtils.getCurrentUser().getId(), m.getOrganization().getId());
  }

  public boolean canRevoke(Long membershipId) {
    return canApprove(membershipId);
  }

  public boolean canCancel(Long membershipId) {
    return membershipRepository.existsByIdAndUser(membershipId, authUtils.getCurrentUser());
  }
}
