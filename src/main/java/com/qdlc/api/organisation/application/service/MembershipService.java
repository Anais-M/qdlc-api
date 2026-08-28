package com.qdlc.api.organisation.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.MembershipMapper;
import com.qdlc.api.organisation.application.MembershipPolicy;
import com.qdlc.api.organisation.application.dto.MembershipResponseDto;
import com.qdlc.api.organisation.application.event.MembershipApprovedEvent;
import com.qdlc.api.organisation.application.event.MembershipRejectedEvent;
import com.qdlc.api.organisation.application.event.MembershipRevokedEvent;
import com.qdlc.api.organisation.application.exception.AlreadyMemberException;
import com.qdlc.api.organisation.application.port.in.ApproveMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.CancelMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.JoinOrganizationUseCase;
import com.qdlc.api.organisation.application.port.in.ListMembershipsQuery;
import com.qdlc.api.organisation.application.port.in.RejectMembershipUseCase;
import com.qdlc.api.organisation.application.port.in.RevokeMembershipUseCase;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class MembershipService
    implements JoinOrganizationUseCase,
        ListMembershipsQuery,
        ApproveMembershipUseCase,
        RejectMembershipUseCase,
        RevokeMembershipUseCase,
        CancelMembershipUseCase {

  private final MembershipRepository membershipRepository;
  private final OrganizationRepository organizationRepository;
  private final MembershipMapper membershipMapper;
  private final MembershipPolicy membershipPolicy;
  private final ApplicationEventPublisher eventPublisher;

  /** The current user requests to join an organization. */
  @Override
  @Transactional
  public MembershipResponseDto join(User user, Long organizationId) {
    Organization organization = organizationRepository.getByIdOrThrow(organizationId);

    Membership existing =
        membershipRepository.findByUserAndOrganization(user, organization).orElse(null);

    if (existing != null && existing.isActiveOrPending()) {
      throw new AlreadyMemberException(user.getId(), organizationId);
    }

    if (existing != null) {
      existing.reopen(); // REVOKED/CANCELLED
    } else {
      existing = Membership.request(user, organization);
    }

    Membership saved = membershipRepository.save(existing);
    log.info("User {} requested membership (PENDING) on org {}", user.getId(), organizationId);
    return membershipMapper.toDto(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public List<MembershipResponseDto> listForOrganization(User actor, Long organizationId) {
    if (!membershipPolicy.canListMemberships(actor, organizationId)) {
      throw new AccessDeniedException("Not allowed to list this organization's memberships");
    }
    return membershipRepository.findByOrganizationId(organizationId).stream()
        .map(membershipMapper::toDto)
        .toList();
  }

  @Override
  @Transactional
  public MembershipResponseDto approve(User admin, Long id) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    if (!membershipPolicy.canApprove(admin, membership)) {
      throw new AccessDeniedException("Not allowed to approve this membership");
    }
    membership.approve(admin);
    log.info("Membership {} approved by user {}", id, admin.getId());

    eventPublisher.publishEvent(
        new MembershipApprovedEvent(
            membership.getUser().getId(), membership.getOrganization().getName()));
    return membershipMapper.toDto(membershipRepository.save(membership));
  }

  @Override
  @Transactional
  public MembershipResponseDto reject(User admin, Long id) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    if (!membershipPolicy.canApprove(admin, membership)) {
      throw new AccessDeniedException("Not allowed to reject this membership");
    }
    membership.reject(admin);
    log.info("Membership {} rejected by user {}", id, admin.getId());

    eventPublisher.publishEvent(
        new MembershipRejectedEvent(
            membership.getUser().getId(), membership.getOrganization().getName()));
    return membershipMapper.toDto(membershipRepository.save(membership));
  }

  @Override
  @Transactional
  public MembershipResponseDto revoke(User admin, Long id, String reason) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    if (!membershipPolicy.canRevoke(admin, membership)) {
      throw new AccessDeniedException("Not allowed to revoke this membership");
    }
    membership.revoke(reason, admin);
    log.info("Membership {} revoked by user {}", id, admin.getId());

    eventPublisher.publishEvent(
        new MembershipRevokedEvent(
            membership.getUser().getId(), membership.getOrganization().getName()));
    return membershipMapper.toDto(membershipRepository.save(membership));
  }

  @Override
  @Transactional
  public MembershipResponseDto cancel(User user, Long id) {
    Membership membership = membershipRepository.getByIdOrThrow(id);
    if (!membershipPolicy.canCancel(user, membership)) {
      throw new AccessDeniedException("Not allowed to cancel this membership");
    }
    membership.cancel(user);
    log.info("Membership {} cancelled by user {}", id, user.getId());
    return membershipMapper.toDto(membershipRepository.save(membership));
  }
}
