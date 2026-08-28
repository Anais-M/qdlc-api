package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.MembershipResponseDto;
import java.util.List;

public interface ListMembershipsQuery {
  List<MembershipResponseDto> listForOrganization(User actor, Long organizationId);
}
