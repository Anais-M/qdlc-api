package com.qdlc.api.organisation.application;

import com.qdlc.api.organisation.presentation.dto.MembershipResponseDto;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.presentation.MembershipMapper;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class MembershipService {

  private final MembershipRepository membershipRepository;
  private final OrganizationRepository organizationRepository;
  private final MembershipMapper membershipMapper;

  /** The current user requests to join an organization. */
  @Transactional
  public MembershipResponseDto join(User user, Long organizationId) {
    Organization organization = organizationRepository.getByIdOrThrow(organizationId);
    if (membershipRepository.existsByUserAndOrganization(user, organization)) {
      throw new AlreadyMemberException(user.getId(), organizationId);
    }
    Membership membership = membershipRepository.save(Membership.request(user, organization));
    log.info("User {} requested membership (PENDING) on org {}", user.getId(), organizationId);
    return membershipMapper.toDto(membership);
  }

  public List<MembershipResponseDto> listForOrganization(Long organizationId) {
    return membershipRepository.findByOrganizationId(organizationId).stream()
        .map(membershipMapper::toDto)
        .toList();
  }

  public MembershipResponseDto get(Long id) {
    return membershipMapper.toDto(membershipRepository.getByIdOrThrow(id));
  }

  @Transactional
  public MembershipResponseDto approve(User admin, Long id) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    membership.approve(admin);
    log.info("Membership {} approved by user {}", id, admin.getId());
    return membershipMapper.toDto(membershipRepository.save(membership));
  }

  @Transactional
  public MembershipResponseDto revoke(User admin, Long id, String reason) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    membership.revoke(reason, admin);
    log.info("Membership {} revoked by user {}", id, admin.getId());
    return membershipMapper.toDto(membershipRepository.save(membership));
  }

  @Transactional
  public MembershipResponseDto cancel(User user, Long id) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    membership.cancel(user);
    log.info("Membership {} cancelled by user {}", id, user.getId());
    return membershipMapper.toDto(membershipRepository.save(membership));
  }
}
