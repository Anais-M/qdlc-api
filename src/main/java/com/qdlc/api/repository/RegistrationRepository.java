package com.qdlc.api.repository;

import com.qdlc.api.domain.entity.Game;
import com.qdlc.api.domain.entity.Registration;
import com.qdlc.api.domain.entity.RegistrationStatus;
import com.qdlc.api.domain.entity.User;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

  long countByGameAndStatus(Game game, RegistrationStatus status);

  Optional<Registration> findByGameIdAndPlayerAndStatusIn(
      Long game_id, User player, List<RegistrationStatus> statuses);

  boolean existsByGameAndPlayerAndStatusIn(
      Game game, User player, Collection<RegistrationStatus> statuses);
}
