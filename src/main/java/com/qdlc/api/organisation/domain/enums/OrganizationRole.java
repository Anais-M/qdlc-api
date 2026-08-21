package com.qdlc.api.organisation.domain.enums;

/** Roles a user can hold within an organization. Cumulative: a member may hold several at once. */
public enum OrganizationRole {
  /** Baseline: belongs to the organization. */
  MEMBER,
  /** Can create games within the organization. */
  GAME_MASTER,
  /** Manages the organization (members, session validation...). */
  ADMIN
}
