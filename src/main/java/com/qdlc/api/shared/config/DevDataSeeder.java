package com.qdlc.api.shared.config;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.identity.domain.UserRepository;
import com.qdlc.api.identity.domain.enums.PlatformRole;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameSystemRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.GameSystem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Seeds demo games at startup under the {@code dev} profile only, so the paginated endpoints can be
 * exercised locally. Idempotent: does nothing when games already exist.
 */
@Slf4j
@Configuration
@Profile("dev")
@RequiredArgsConstructor
public class DevDataSeeder {

  private static final int GAME_COUNT = 30;

  private final UserRepository userRepository;
  private final GameRepository gameRepository;
  private final GameSystemRepository gameSystemRepository;
  private final PasswordEncoder passwordEncoder;

  @Bean
  CommandLineRunner seedGames() {
    return args -> {
      if (gameRepository.count() > 0) {
        return;
      }
      User gameMaster = getOrCreateGameMaster();
      GameSystem system =
          gameSystemRepository
              .findByName("Autre")
              .orElseThrow(() -> new IllegalStateException("Seed 'Autre' manquant"));

      List<Game> games = new ArrayList<>();
      for (int i = 1; i <= GAME_COUNT; i++) {
        games.add(
            Game.builder()
                .name("Partie #" + i)
                .description("Jeu de démo n°" + i)
                .nbPlayers(2 + (i % 5))
                .gameMaster(gameMaster)
                .gameSystem(system)
                .build());
      }
      gameRepository.saveAll(games);
      log.info("Dev seed: inserted {} games for {}", games.size(), gameMaster.getEmail());
    };
  }

  @Bean
  CommandLineRunner seedAdmin() {
    return args -> {
      if (userRepository.findByEmail("admin@dev.local").isPresent()) {
        return;
      }
      User admin =
          User.builder()
              .fullName("Dev Admin")
              .email("admin@dev.local")
              .password(passwordEncoder.encode("Password123!"))
              .roles(new HashSet<>(Set.of(PlatformRole.ADMIN)))
              .build();
      userRepository.save(admin);
      log.info("Dev seed: created platform admin {}", admin.getEmail());
    };
  }

  private User getOrCreateGameMaster() {
    return userRepository
        .findByEmail("gm@dev.local")
        .orElseGet(
            () ->
                userRepository.save(
                    User.builder()
                        .fullName("Dev Game Master")
                        .email("gm@dev.local")
                        .password(passwordEncoder.encode("Password123!"))
                        .build()));
  }
}
