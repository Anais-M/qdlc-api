package com.qdlc.api.organisation.application;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.application.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import com.qdlc.api.organisation.application.event.OrganizationApprovedEvent;
import com.qdlc.api.organisation.application.event.OrganizationRejectedEvent;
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
public class OrganizationService {

  private final OrganizationRepository organizationRepository;
  private final MembershipRepository membershipRepository;
  private final OrganizationMapper organizationMapper;
  private final ApplicationEventPublisher eventPublisher;

  @Transactional
  public OrganizationResponseDto create(CreateOrganizationRequestDto dto, User user) {
    log.info("Creating organization: {}", dto.name());
    Organization organization =
        Organization.create(dto.name(), dto.description(), dto.city(), dto.contact(), user);
    Organization saved = organizationRepository.save(organization);
    return organizationMapper.toDto(saved);
  }

  public OrganizationResponseDto get(Long id) {
    return organizationMapper.toDto(organizationRepository.getByIdOrThrow(id));
  }

  public List<OrganizationResponseDto> getAll() {
    return organizationRepository.findAll().stream().map(organizationMapper::toDto).toList();
  }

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
