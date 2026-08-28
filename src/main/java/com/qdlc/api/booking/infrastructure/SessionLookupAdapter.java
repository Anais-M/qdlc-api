package com.qdlc.api.booking.infrastructure;

import com.qdlc.api.booking.application.port.out.SessionLookupPort;
import com.qdlc.api.tabletop.domain.SessionRepository;
import com.qdlc.api.tabletop.domain.entity.Session;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class SessionLookupAdapter implements SessionLookupPort {

  private final SessionRepository sessionRepository;

  @Override
  public Session getById(Long sessionId) {
    return sessionRepository.getByIdOrThrow(sessionId);
  }
}
