package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.Organization;
import com.qdlc.api.exception.OrganizationNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {

  /** Loads an organization by id or throws {@link OrganizationNotFoundException}. */
  default Organization getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new OrganizationNotFoundException(id));
  }
}
