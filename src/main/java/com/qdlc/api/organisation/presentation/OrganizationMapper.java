package com.qdlc.api.organisation.presentation;
import com.qdlc.api.organisation.presentation.dto.OrganizationResponseDto;
import com.qdlc.api.shared.config.CentralMapperConfig;

import com.qdlc.api.organisation.presentation.dto.CreateOrganizationRequestDto;
import com.qdlc.api.organisation.domain.Organization;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = CentralMapperConfig.class)
public interface OrganizationMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Organization toEntity(CreateOrganizationRequestDto dto);

  OrganizationResponseDto toDto(Organization organization);
}
