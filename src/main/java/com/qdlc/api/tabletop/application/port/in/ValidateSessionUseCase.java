package com.qdlc.api.tabletop.application.port.in;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.dto.SessionResponseDto;

public interface ValidateSessionUseCase {
  SessionResponseDto validate(Long sessionId, User admin);
}
