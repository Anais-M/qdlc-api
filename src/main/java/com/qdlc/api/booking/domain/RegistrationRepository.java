package com.qdlc.api.booking.domain;

import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Game;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

  long countByGameAndStatus(Game game, RegistrationStatus status);

  Optional<Registration> findByGameIdAndPlayerAndStatusIn(
      Long gameId, User player, List<RegistrationStatus> statuses);

  Optional<Registration> findByGameAndPlayer(Game game, User player);
}
