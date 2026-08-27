package com.qdlc.api.tabletop.application;

import com.qdlc.api.shared.config.CentralMapperConfig;
import com.qdlc.api.tabletop.application.dto.SessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.domain.entity.Session;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = CentralMapperConfig.class)
public interface SessionMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "game", ignore = true)
  @Mapping(target = "slot", ignore = true)
  @Mapping(target = "sessionDate", ignore = true)
  @Mapping(target = "status", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Session toEntity(SessionDto dto);

  SessionResponseDto toResponseDto(Session session);
}
