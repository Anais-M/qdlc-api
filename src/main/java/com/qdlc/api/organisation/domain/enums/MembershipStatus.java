package com.qdlc.api.organisation.domain.enums;

public enum MembershipStatus {
  PENDING, // created, pending approval or rejection
  ACTIVE, // Admin approved registration
  REVOKED, // Admin revoked registration
  REJECTED, // Admin rejected registration
  CANCELLED, // user cancels membership
}
