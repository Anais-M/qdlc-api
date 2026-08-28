package com.qdlc.api.tabletop.application;

import com.qdlc.api.shared.config.CentralMapperConfig;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;
import com.qdlc.api.tabletop.domain.entity.Session;
import org.mapstruct.Mapper;

@Mapper(config = CentralMapperConfig.class)
public interface SessionMapper {
  SessionResponseDto toResponseDto(Session session);
}
