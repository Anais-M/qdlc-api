package com.qdlc.api.organisation.application;

import com.qdlc.api.organisation.presentation.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.presentation.dto.OrganizationResponseDto;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.organisation.presentation.OrganizationMapper;
import com.qdlc.api.organisation.domain.OrganizationRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class OrganizationService {

  private final OrganizationRepository organizationRepository;
  private final OrganizationMapper organizationMapper;

  @Transactional
  public OrganizationResponseDto create(CreateOrganizationRequestDto dto) {
    log.info("Creating organization: {}", dto.name());
    Organization saved = organizationRepository.save(organizationMapper.toEntity(dto));
    return organizationMapper.toDto(saved);
  }

  public OrganizationResponseDto get(Long id) {
    return organizationMapper.toDto(organizationRepository.getByIdOrThrow(id));
  }

  public List<OrganizationResponseDto> getAll() {
    return organizationRepository.findAll().stream().map(organizationMapper::toDto).toList();
  }
}
