package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.BookSessionDto;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;

public interface BookSessionUseCase {
  SessionResponseDto book(BookSessionDto dto, Long gameId, User currentUser);
}
