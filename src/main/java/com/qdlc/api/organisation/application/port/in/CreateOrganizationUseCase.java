package com.qdlc.api.organisation.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;

public interface CreateOrganizationUseCase {
  OrganizationResponseDto create(CreateOrganizationRequestDto dto, User user);
}
