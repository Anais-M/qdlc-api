package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.GameSystem;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameSystemRepository extends JpaRepository<GameSystem, Long> {
  Optional<GameSystem> findByName(String name);
}
