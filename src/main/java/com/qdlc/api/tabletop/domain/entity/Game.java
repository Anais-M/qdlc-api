package com.qdlc.api.tabletop.domain.entity;

import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.domain.GameStatus;
import com.qdlc.api.tabletop.domain.exception.GameFullException;
import com.qdlc.api.tabletop.domain.exception.GameNotAvailableException;
import com.qdlc.api.tabletop.domain.exception.InvalidGameException;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Game {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  private String description;

  @Column(nullable = false)
  private Integer nbPlayers;

  @Column(nullable = false)
  private Integer minPlayers;

  @ManyToOne
  @JoinColumn(nullable = false)
  private GameSystem gameSystem;

  @Builder.Default
  @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Session> sessions = new ArrayList<>();

  @ManyToOne private Organization organization;

  @ManyToOne
  @JoinColumn(nullable = false)
  private User gameMaster;

  @OneToMany(mappedBy = "game")
  private List<Registration> registrations = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  @Builder.Default
  @Column(nullable = false, length = 20)
  private GameStatus status = GameStatus.OPEN;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public static Game createPublic(
      String name,
      String description,
      Integer minPlayers,
      Integer nbPlayers,
      User gameMaster,
      GameSystem gameSystem) {

    Game game =
        Game.builder()
            .name(name)
            .description(description)
            .minPlayers(minPlayers)
            .nbPlayers(nbPlayers)
            .gameMaster(gameMaster)
            .gameSystem(gameSystem)
            .build();
    game.ensureValidPlayerBounds();
    return game;
  }

  public static Game createForOrganization(
      String name,
      String description,
      Integer minPlayers,
      Integer nbPlayers,
      User gameMaster,
      GameSystem gameSystem,
      Organization organization) {
    Game game =
        Game.builder()
            .name(name)
            .description(description)
            .minPlayers(minPlayers)
            .nbPlayers(nbPlayers)
            .gameMaster(gameMaster)
            .gameSystem(gameSystem)
            .organization(organization)
            .build();
    game.ensureValidPlayerBounds();
    return game;
  }

  public void update(String name, String description, Integer minPlayers, Integer nbPlayers) {
    if (name != null) this.name = name;
    if (description != null) this.description = description;
    if (minPlayers != null) this.minPlayers = minPlayers;
    if (nbPlayers != null) this.nbPlayers = nbPlayers;
    ensureValidPlayerBounds();
  }

  public boolean hasPlayers() {
    return !registrations.isEmpty();
  }

  /** Returns true when the given user is this game's game master. */
  public boolean isOwnedBy(User user) {
    return gameMaster.getId().equals(user.getId());
  }

  public void cancel() {
    if (status == GameStatus.CANCELLED) {
      return;
    }

    status = GameStatus.CANCELLED;
  }

  public void ensureCanRegister(long approvedPlayers) {
    if (status != GameStatus.OPEN) {
      throw new GameNotAvailableException(id);
    }

    if (approvedPlayers >= nbPlayers) {
      throw new GameFullException(id);
    }
  }

  public void ensureValidPlayerBounds() {
    if (minPlayers != null && minPlayers > nbPlayers) {
      throw new InvalidGameException(
          "Le minimum de joueurs ne peut pas dépasser le nombre de joueurs");
    }
  }
}
