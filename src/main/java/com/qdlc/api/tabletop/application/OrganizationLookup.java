package com.qdlc.api.tabletop.application;

import com.qdlc.api.organisation.domain.Organization;

public interface OrganizationLookup {
  Organization getById(Long organizationId);
}
