package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.SessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;

public interface CreateSessionUseCase {
  SessionResponseDto createSession(SessionDto sessionDto, Long gameId, User currentUser);
}
