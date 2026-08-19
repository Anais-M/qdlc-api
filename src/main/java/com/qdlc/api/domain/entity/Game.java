package com.qdlc.api.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Getter
@Setter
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

  @ManyToOne
  @JoinColumn(nullable = false)
  private GameSystem gameSystem;

  @Builder.Default
  @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Session> sessions = new ArrayList<>();

  @ManyToOne
  @JoinColumn(nullable = false)
  private User gameMaster;

  @Builder.Default
  @ManyToMany
  @JoinTable(
      name = "user_game",
      joinColumns = @JoinColumn(name = "game_id"),
      inverseJoinColumns = @JoinColumn(name = "user_id"))
  private List<User> players = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  @Builder.Default
  @Column(nullable = false, length = 20)
  private GameStatus status = GameStatus.OPEN;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public static Game create(
      String name, String description, Integer nbPlayers, User gameMaster, GameSystem gameSystem) {
    return Game.builder()
        .name(name)
        .description(description)
        .nbPlayers(nbPlayers)
        .gameMaster(gameMaster)
        .gameSystem(gameSystem)
        .build();
  }

  public void addSession(Session session) {
    sessions.add(session);
    session.setGame(this);
  }

  public boolean hasPlayers() {
    return !players.isEmpty();
  }

  /** Returns true when the given user is this game's game master. */
  public boolean isOwnedBy(User user) {
    return gameMaster.getId().equals(user.getId());
  }

  public void cancel() {
    this.status = GameStatus.CANCELLED;
  }

  public void registerPlayer(User player) {
    /* if (deleted) {
      throw new GameNotAvailableException("Cette partie n'existe plus");
    }
    if (players.size() >= nbPlayers) {
      throw new GameFullException("Cette partie est complète");
    }
    if (players.contains(player)) {
      throw new AlreadyRegisteredException("Vous êtes déjà inscrit");
    }*/
    players.add(player);
  }
}
