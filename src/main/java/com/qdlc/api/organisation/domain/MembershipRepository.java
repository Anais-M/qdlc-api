package com.qdlc.api.organisation.domain;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.enums.MembershipStatus;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import com.qdlc.api.organisation.domain.exception.MembershipNotFoundException;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipRepository extends JpaRepository<Membership, Long> {

  /** Loads a membership by id or throws {@link MembershipNotFoundException}. */
  default Membership getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new MembershipNotFoundException(id));
  }

  boolean existsByUserAndOrganization(User user, Organization organization);

  List<Membership> findByOrganizationId(Long organizationId);

  boolean existsByUser_IdAndOrganization_IdAndStatus(
          Integer userId, Long organizationId, MembershipStatus status);

  boolean existsByUser_IdAndOrganization_IdAndStatusAndRoles_Role(
      Integer userId, Long organizationId, MembershipStatus status, OrganizationRole role);

  boolean existsByUser_IdAndOrganization_IdAndStatusAndRoles_RoleIn(
      Integer userId,
      Long organizationId,
      MembershipStatus status,
      Collection<OrganizationRole> roles);

  boolean existsByIdAndUser(Long id, User user);
}
