package com.qdlc.api.tabletop.application.port.out;

import com.qdlc.api.organisation.domain.Organization;

public interface OrganizationLookupPort {
  Organization getById(Long organizationId);
}
