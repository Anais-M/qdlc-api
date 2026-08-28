package com.qdlc.api.organisation.application.service;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.OrganizationMapper;
import com.qdlc.api.organisation.application.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import com.qdlc.api.organisation.application.event.OrganizationApprovedEvent;
import com.qdlc.api.organisation.application.event.OrganizationRejectedEvent;
import com.qdlc.api.organisation.application.port.in.ApproveOrganizationUseCase;
import com.qdlc.api.organisation.application.port.in.CreateOrganizationUseCase;
import com.qdlc.api.organisation.application.port.in.GetOrganizationQuery;
import com.qdlc.api.organisation.application.port.in.ListOrganizationsQuery;
import com.qdlc.api.organisation.application.port.in.RejectOrganizationUseCase;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRepository;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class OrganizationService
    implements CreateOrganizationUseCase,
        GetOrganizationQuery,
        ListOrganizationsQuery,
        ApproveOrganizationUseCase,
        RejectOrganizationUseCase {

  private final OrganizationRepository organizationRepository;
  private final MembershipRepository membershipRepository;
  private final OrganizationMapper organizationMapper;
  private final ApplicationEventPublisher eventPublisher;

  @Override
  @Transactional
  public OrganizationResponseDto create(CreateOrganizationRequestDto dto, User user) {
    log.info("Creating organization: {}", dto.name());
    Organization organization =
        Organization.create(dto.name(), dto.description(), dto.city(), dto.contact(), user);
    Organization saved = organizationRepository.save(organization);
    return organizationMapper.toDto(saved);
  }

  @Override
  @Transactional(readOnly = true)
  public OrganizationResponseDto get(Long id) {
    return organizationMapper.toDto(organizationRepository.getByIdOrThrow(id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<OrganizationResponseDto> getAll() {
    return organizationRepository.findAll().stream().map(organizationMapper::toDto).toList();
  }

  @Override
  @Transactional
  public OrganizationResponseDto approve(Long orgId) {
    Organization org = organizationRepository.getByIdOrThrow(orgId);
    org.approve();
    organizationRepository.save(org);
    membershipRepository.save(Membership.founder(org.getCreatedBy(), org));

    eventPublisher.publishEvent(
        new OrganizationApprovedEvent(org.getId(), org.getCreatedBy().getId(), org.getName()));

    return organizationMapper.toDto(org);
  }

  @Override
  @Transactional
  public OrganizationResponseDto reject(Long orgId) {
    Organization org = organizationRepository.getByIdOrThrow(orgId);
    org.reject();
    organizationRepository.save(org);

    eventPublisher.publishEvent(
        new OrganizationRejectedEvent(org.getId(), org.getCreatedBy().getId(), org.getName()));

    return organizationMapper.toDto(org);
  }
}
