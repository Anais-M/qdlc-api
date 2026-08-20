package com.qdlc.api.organisation.domain;

import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.application.OrganizationNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {

  /** Loads an organization by id or throws {@link OrganizationNotFoundException}. */
  default Organization getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new OrganizationNotFoundException(id));
  }
}
