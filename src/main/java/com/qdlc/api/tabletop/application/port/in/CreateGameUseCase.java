package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.CreateGameRequestDto;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;

public interface CreateGameUseCase {
  GameResponseDto createGame(CreateGameRequestDto gameDto, User gameMaster);
}
