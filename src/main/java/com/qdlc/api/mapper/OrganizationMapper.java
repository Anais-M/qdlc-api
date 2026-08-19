package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.CreateOrganizationRequestDto;
import com.qdlc.api.domain.dto.OrganizationResponseDto;
import com.qdlc.api.domain.entity.Organization;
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
