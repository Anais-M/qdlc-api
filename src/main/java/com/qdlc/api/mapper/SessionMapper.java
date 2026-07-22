package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.SessionDto;
import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.Session;
import java.util.List;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SessionMapper {

  @Mapping(target = "game", expression = "java(game)")
  @Mapping(target = "id", ignore = true)
  Session toEntity(SessionDto dto, @Context Game game);

  default List<Session> toEntityList(List<SessionDto> dtos, @Context Game game) {
    if (dtos == null) {
      return List.of();
    }
    return dtos.stream()
            .map(dto -> toEntity(dto, game))
            .toList();

  }
}