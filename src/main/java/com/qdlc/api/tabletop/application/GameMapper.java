package com.qdlc.api.tabletop.application;

import com.qdlc.api.shared.config.CentralMapperConfig;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.dto.UpdateGameRequestDto;
import com.qdlc.api.tabletop.domain.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = CentralMapperConfig.class)
public interface GameMapper {

  GameResponseDto toDto(Game game);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "gameMaster", ignore = true)
  @Mapping(target = "organization", ignore = true)
  @Mapping(target = "gameSystem", ignore = true)
  @Mapping(target = "status", ignore = true)
  @Mapping(target = "registrations", ignore = true)
  @Mapping(target = "sessions", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  void update(UpdateGameRequestDto updateGameDto, @MappingTarget Game game);
}
