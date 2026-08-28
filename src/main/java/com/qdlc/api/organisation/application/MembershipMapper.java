package com.qdlc.api.organisation.application;

import com.qdlc.api.organisation.application.dto.MembershipResponseDto;
import com.qdlc.api.organisation.domain.Membership;
import com.qdlc.api.organisation.domain.MembershipRole;
import com.qdlc.api.organisation.domain.enums.OrganizationRole;
import com.qdlc.api.shared.config.CentralMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = CentralMapperConfig.class)
public interface MembershipMapper {

  @Mapping(target = "organizationId", source = "organization.id")
  @Mapping(target = "userId", source = "user.id")
  @Mapping(target = "userFullName", source = "user.fullName")
  MembershipResponseDto toDto(Membership membership);

  /** Flattens each {@link MembershipRole} to its {@link OrganizationRole} for the response. */
  default OrganizationRole toRole(MembershipRole membershipRole) {
    return membershipRole.getRole();
  }
}
