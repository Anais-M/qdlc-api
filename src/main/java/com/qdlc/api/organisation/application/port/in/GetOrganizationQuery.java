package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;

public interface GetOrganizationQuery {
  OrganizationResponseDto get(Long id);
}
