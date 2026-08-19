package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.exception.GameNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {

  /** Loads a game by id or throws {@link GameNotFoundException} */
  default Game getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new GameNotFoundException(id));
  }
}
