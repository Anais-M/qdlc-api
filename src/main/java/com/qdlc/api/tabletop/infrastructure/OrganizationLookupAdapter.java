package com.qdlc.api.tabletop.infrastructure;

import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import com.qdlc.api.tabletop.application.OrganizationLookup;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class OrganizationLookupAdapter implements OrganizationLookup {

  private final OrganizationRepository organizationRepository;

  @Override
  public Organization getById(Long organizationId) {
    return organizationRepository.getByIdOrThrow(organizationId);
  }
}
