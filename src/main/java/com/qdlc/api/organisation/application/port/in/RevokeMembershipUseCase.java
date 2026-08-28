package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.MembershipResponseDto;

public interface RevokeMembershipUseCase {
  MembershipResponseDto revoke(User admin, Long id, String reason);
}
