package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.SessionDto;
import com.qdlc.api.domain.entity.Session;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SessionMapper {

  @Mapping(target = "id", ignore = true)
  Session toEntity(SessionDto dto);
}
