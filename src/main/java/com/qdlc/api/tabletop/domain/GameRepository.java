package com.qdlc.api.tabletop.domain;

import com.qdlc.api.tabletop.domain.Game;
import com.qdlc.api.tabletop.application.GameNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {

  /** Loads a game by id or throws {@link GameNotFoundException} */
  default Game getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new GameNotFoundException(id));
  }
}
