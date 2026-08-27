package com.qdlc.api.tabletop.infrastructure;

import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import com.qdlc.api.tabletop.application.port.out.OrganizationLookupPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class OrganizationLookupAdapter implements OrganizationLookupPort {

  private final OrganizationRepository organizationRepository;

  @Override
  public Organization getByIdOrThrow(Long organizationId) {
    return organizationRepository.getByIdOrThrow(organizationId);
  }
}
