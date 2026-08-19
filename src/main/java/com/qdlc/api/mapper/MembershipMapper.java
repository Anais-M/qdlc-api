package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.MembershipResponseDto;
import com.qdlc.api.domain.entity.Membership;
import com.qdlc.api.domain.entity.MembershipRole;
import com.qdlc.api.domain.entity.OrganizationRole;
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
