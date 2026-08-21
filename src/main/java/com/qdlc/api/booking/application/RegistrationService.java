package com.qdlc.api.booking.application;

import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.booking.domain.RegistrationRepository;
import com.qdlc.api.booking.domain.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.GameRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class RegistrationService {
  private final RegistrationRepository registrationRepository;
  private final GameRepository gameRepository;

  @Transactional
  public void register(User player, Long gameId) {
    Game game = gameRepository.getByIdOrThrow(gameId);


    if (this.alreadyRegistered(player, game)) {
      throw new AlreadyRegisteredException(game.getId(), player.getId());
    }

    long approvedPlayers =
            registrationRepository.countByGameAndStatus(game, RegistrationStatus.APPROVED);

    game.ensureCanRegister(approvedPlayers);

    Registration registration = Registration.create(player, game);

    registrationRepository.save(registration);
    log.info("Player {} registered (PENDING) on game {}", player.getId(), gameId);
  }

  @Transactional
  public void unregister(User player, Long gameId) {
    List<RegistrationStatus> validStatus =
        List.of(RegistrationStatus.PENDING, RegistrationStatus.APPROVED);

    Registration reg =
        registrationRepository
            .findByGameIdAndPlayerAndStatusIn(gameId, player, validStatus)
            .orElseThrow(() -> new NotRegisteredException(gameId, player.getId()));
    reg.cancel();
    registrationRepository.save(reg);
  }

  private boolean alreadyRegistered(User player, Game game) {
    return registrationRepository.existsByGameAndPlayerAndStatusIn(
        game, player, List.of(RegistrationStatus.PENDING, RegistrationStatus.APPROVED));
  }
}
