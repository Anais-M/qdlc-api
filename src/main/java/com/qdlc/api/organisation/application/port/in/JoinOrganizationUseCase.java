package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.MembershipResponseDto;

public interface JoinOrganizationUseCase {
  MembershipResponseDto join(User user, Long organizationId);
}
