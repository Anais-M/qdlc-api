package com.qdlc.api.booking.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface ApproveRegistrationUseCase {
  void approve(Long registrationId, User gameMaster);
}
