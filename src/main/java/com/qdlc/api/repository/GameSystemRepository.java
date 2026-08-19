package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.GameSystem;
import com.qdlc.api.exception.GameSystemNotFoundException;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameSystemRepository extends JpaRepository<GameSystem, Long> {
  Optional<GameSystem> findByName(String name);

  /** Loads a game system by id or throws {@link GameSystemNotFoundException}. */
  default GameSystem getByIdOrThrow(Long id) {
    return findById(id).orElseThrow(() -> new GameSystemNotFoundException(id));
  }
}
