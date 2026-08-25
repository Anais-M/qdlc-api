package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.dto.UpdateGameRequestDto;

public interface UpdateGameUseCase {
  GameResponseDto updateGame(Long id, UpdateGameRequestDto updateGameDto, User currentUser);
}
