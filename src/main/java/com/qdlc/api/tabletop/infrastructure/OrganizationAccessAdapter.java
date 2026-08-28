package com.qdlc.api.tabletop.infrastructure;

import com.qdlc.api.organisation.application.MembershipPolicy;
import com.qdlc.api.tabletop.application.port.out.OrganizationAccessPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class OrganizationAccessAdapter implements OrganizationAccessPort {

  private final MembershipPolicy membershipPolicy;

  @Override
  public boolean canCreateGameFor(Integer userId, Long organizationId) {
    return membershipPolicy.isActiveGm(userId, organizationId);
  }

  @Override
  public boolean isOrganizationAdmin(Integer userId, Long organizationId) {
    return membershipPolicy.isActiveAdmin(userId, organizationId);
  }
}
