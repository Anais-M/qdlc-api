package com.qdlc.api.organisation.domain.enums;

public enum OrganizationStatus {
  PENDING, // created, pending approval or rejection by QDLC ADMIN
  ACTIVE, // Admin approved
  REJECTED, // rejected creation
  DELETED, // creator delete organization
}
