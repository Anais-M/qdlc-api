package com.qdlc.api.booking.domain;

import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Session;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

  long countBySessionAndStatus(Session session, RegistrationStatus status);

  Optional<Registration> findBySessionIdAndPlayerAndStatusIn(
      Long sessionId, User player, List<RegistrationStatus> statuses);

  Optional<Registration> findBySessionAndPlayer(Session session, User player);
}
