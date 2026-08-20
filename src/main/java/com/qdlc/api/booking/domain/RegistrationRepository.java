package com.qdlc.api.booking.domain;

import com.qdlc.api.tabletop.domain.Game;
import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.booking.domain.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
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
