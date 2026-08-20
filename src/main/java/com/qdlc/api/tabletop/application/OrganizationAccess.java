package com.qdlc.api.tabletop.application;

public interface OrganizationAccess {

  /** Whether the user may create a game on behalf of this organisation (game master or admin). */
  boolean canCreateGameFor(Integer userId, Long organizationId);

  /** Whether the user administers this organisation (e.g. may manage its games). */
  boolean isOrganizationAdmin(Integer userId, Long organizationId);
}
