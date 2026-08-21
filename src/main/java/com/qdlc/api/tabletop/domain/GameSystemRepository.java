package com.qdlc.api.tabletop.domain;

import com.qdlc.api.tabletop.application.exception.GameSystemNotFoundException;
import com.qdlc.api.tabletop.domain.entity.GameSystem;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameSystemRepository extends JpaRepository<GameSystem, Long> {
  Optional<GameSystem> findByName(String name);

  /** Loads a game system by id or throws {@link GameSystemNotFoundException}. */
  default GameSystem getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new GameSystemNotFoundException(id));
  }
}
