package com.qdlc.api.tabletop.application.port.out;

public interface OrganizationAccessPort {

  /** Whether the user may create a game on behalf of this organization (game master or admin). */
  boolean canCreateGameFor(Integer userId, Long organizationId);

  /** Whether the user administers this organization (e.g. may manage its games). */
  boolean isOrganizationAdmin(Integer userId, Long organizationId);
}
