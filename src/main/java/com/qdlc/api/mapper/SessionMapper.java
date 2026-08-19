package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.SessionDto;
import com.qdlc.api.domain.dto.SessionResponseDto;
import com.qdlc.api.domain.entity.Session;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = CentralMapperConfig.class)
public interface SessionMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "game", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Session toEntity(SessionDto dto);

  SessionResponseDto toResponseDto(Session session);
}
