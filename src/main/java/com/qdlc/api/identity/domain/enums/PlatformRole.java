package com.qdlc.api.identity.domain.enums;

/** Platform-wide role carried by the security token (distinct from per-organization roles). */
public enum PlatformRole {
  USER, // baseline authenticated user
  ADMIN, // platform administrator (webmaster)
}
