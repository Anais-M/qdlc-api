package com.qdlc.api.booking.domain.enums;

public enum RegistrationStatus {
  PENDING, // created, pending approval or rejection
  APPROVED, // GM or Admin approved
  REJECTED, // GM or Admin rejected
  CANCELLED, // user cancels
}
