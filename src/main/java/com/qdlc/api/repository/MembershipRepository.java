package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.Membership;
import com.qdlc.api.domain.entity.Organization;
import com.qdlc.api.domain.entity.User;
import com.qdlc.api.exception.MembershipNotFoundException;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepository extends JpaRepository<Membership, Long> {

  /** Loads a membership by id or throws {@link MembershipNotFoundException}. */
  default Membership getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new MembershipNotFoundException(id));
  }

  boolean existsByUserAndOrganization(User user, Organization organization);

  List<Membership> findByOrganizationId(Long organizationId);
}
