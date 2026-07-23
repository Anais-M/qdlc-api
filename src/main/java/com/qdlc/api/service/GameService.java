package com.qdlc.api.service;

import com.qdlc.api.domain.dto.CreateGameRequestDto;
import com.qdlc.api.domain.dto.GameResponseDto;
import com.qdlc.api.domain.dto.UpdateGameRequestDto;
import com.qdlc.api.domain.entity.User;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public interface GameService {
  GameResponseDto getGame(@NotNull Long id);

  List<GameResponseDto> getGames();

  GameResponseDto createGame(CreateGameRequestDto gameDto, User user);

  GameResponseDto updateGame(Long id, @NotNull UpdateGameRequestDto updateGameDto);

  void deleteGame(@NotNull Long id);
}
