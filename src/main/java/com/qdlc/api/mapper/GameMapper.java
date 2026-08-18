package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.domain.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface GameMapper {

  GameResponseDto toDto(Game game);

  @Mapping(target = "gameMaster", ignore = true)
  @Mapping(target = "deleted", ignore = true)
  @Mapping(target = "players", ignore = true)
  @Mapping(target = "sessions", ignore = true)
  @Mapping(target = "id", ignore = true)
  void update(UpdateGameRequestDto updateGameDto, @MappingTarget Game game);
}
