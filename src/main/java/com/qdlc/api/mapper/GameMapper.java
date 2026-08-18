package com.qdlc.api.mapper;

import com.qdlc.api.domain.dto.CreateGameRequestDto;
import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(
    componentModel = "spring",
    uses = {SessionMapper.class})
public abstract class GameMapper {

  @Autowired protected SessionMapper sessionMapper;

  public abstract GameResponseDto toDto(Game game);

  public Game toEntity(CreateGameRequestDto dto, User gameMaster) {
    Game game =
        Game.builder()
            .name(dto.name())
            .description(dto.description())
            .nbPlayers(dto.nbPlayers())
            .deleted(false)
            .gameMaster(gameMaster)
            .build();

    if (dto.sessions() != null) {
      game.setSessions(sessionMapper.toEntityList(dto.sessions(), game));
    }

    return game;
  }

  @Mapping(target = "gameMaster", ignore = true)
  @Mapping(target = "deleted", ignore = true)
  @Mapping(target = "players", ignore = true)
  @Mapping(target = "sessions", ignore = true)
  @Mapping(target = "id", ignore = true)
  public abstract void update(UpdateGameRequestDto updateGameDto, @MappingTarget Game game);
}
