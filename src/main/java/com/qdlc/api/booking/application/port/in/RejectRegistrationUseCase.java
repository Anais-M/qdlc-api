package com.qdlc.api.booking.application.port.in;

import com.qdlc.api.identity.domain.User;

public interface RejectRegistrationUseCase {
  void reject(Long registrationId, User gameMaster);
}
