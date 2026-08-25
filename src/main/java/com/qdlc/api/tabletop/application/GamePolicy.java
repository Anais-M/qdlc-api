package com.qdlc.api.tabletop.application;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.application.port.out.OrganizationAccessPort;
import com.qdlc.api.tabletop.domain.entity.Game;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Authorization rules for a game. */
@Component
@RequiredArgsConstructor
public class GamePolicy {
  private final OrganizationAccessPort organizationAccess;

  /** Editing a game's content is reserved to its author (the game master). */
  public boolean canEdit(User user, Game game) {
    return game.isOwnedBy(user);
  }

  /** Moderating (delete/cancel) a game is allowed to its author or an admin of its organization. */
  public boolean canModerate(User user, Game game) {
    return game.isOwnedBy(user)
        || (game.getOrganization() != null
            && organizationAccess.isOrganizationAdmin(
                user.getId(), game.getOrganization().getId()));
  }
}
