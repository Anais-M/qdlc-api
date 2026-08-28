package com.qdlc.api.booking.application.port.out;

public interface SessionConfirmationPort {
  void confirmIfReady(Long sessionId, long approvedCount);
}
