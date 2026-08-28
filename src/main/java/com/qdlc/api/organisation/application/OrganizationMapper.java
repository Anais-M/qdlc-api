package com.qdlc.api.organisation.application;

import com.qdlc.api.organisation.application.dto.OrganizationResponseDto;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.shared.config.CentralMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface OrganizationMapper {

  OrganizationResponseDto toDto(Organization organization);
}
