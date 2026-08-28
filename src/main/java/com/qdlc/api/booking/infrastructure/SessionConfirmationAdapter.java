package com.qdlc.api.booking.infrastructure;

import com.qdlc.api.booking.application.port.out.SessionConfirmationPort;
import com.qdlc.api.tabletop.application.service.SessionConfirmationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class SessionConfirmationAdapter implements SessionConfirmationPort {
  private final SessionConfirmationService sessionConfirmationService;

  @Override
  public void confirmIfReady(Long sessionId, long approvedCount) {
    sessionConfirmationService.confirmIfReady(sessionId, approvedCount);
  }
}
