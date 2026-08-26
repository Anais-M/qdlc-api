package com.qdlc.api.booking.application.service;

import com.qdlc.api.booking.application.exception.AlreadyRegisteredException;
import com.qdlc.api.booking.application.exception.NotRegisteredException;
import com.qdlc.api.booking.application.port.in.RegisterToGameUseCase;
import com.qdlc.api.booking.application.port.in.UnregisterFromGameUseCase;
import com.qdlc.api.booking.application.port.out.GameLookupPort;
import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.booking.domain.RegistrationRepository;
import com.qdlc.api.booking.domain.enums.RegistrationStatus;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.tabletop.domain.entity.Game;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@AllArgsConstructor
@Service
public class RegistrationService implements RegisterToGameUseCase, UnregisterFromGameUseCase {
  private final RegistrationRepository registrationRepository;
  private final GameLookupPort gameLookup;

  @Override
  @Transactional
  public void register(User player, Long gameId) {
    Game game = gameLookup.getById(gameId);

    Registration reg = registrationRepository.findByGameAndPlayer(game, player).orElse(null);

    if (reg != null && reg.isActive()) {
      throw new AlreadyRegisteredException(game.getId(), player.getId());
    }

    long approved = registrationRepository.countByGameAndStatus(game, RegistrationStatus.APPROVED);
    game.ensureCanRegister(approved);

    if (reg != null) {
      reg.reopen(); // CANCELLED/REJECTED
    } else {
      reg = Registration.create(player, game);
    }
    registrationRepository.save(reg);
    log.info("Player {} registered (PENDING) on game {}", player.getId(), gameId);
  }

  @Override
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
}
