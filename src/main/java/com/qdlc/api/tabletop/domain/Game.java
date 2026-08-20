package com.qdlc.api.tabletop.domain;

import com.qdlc.api.booking.application.AlreadyRegisteredException;
import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.application.GameFullException;
import com.qdlc.api.tabletop.application.GameNotAvailableException;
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

  public static Game create(
      String name,
      String description,
      Integer nbPlayers,
      User gameMaster,
      GameSystem gameSystem,
      Organization organization) {
    return Game.builder()
        .name(name)
        .description(description)
        .nbPlayers(nbPlayers)
        .gameMaster(gameMaster)
        .gameSystem(gameSystem)
        .organization(organization)
        .build();
  }

  public void addSession(Session session) {
    sessions.add(session);
    session.setGame(this);
  }

  public boolean hasPlayers() {
    return !registrations.isEmpty();
  }

  /** Returns true when the given user is this game's game master. */
  public boolean isOwnedBy(User user) {
    return gameMaster.getId().equals(user.getId());
  }

  public void cancel() {
    this.status = GameStatus.CANCELLED;
  }

  /**
   * @param player the user attempting to register
   * @param approvedCount confirmed seats already taken
   * @param alreadyRegistered whether the player already holds an active registration
   * @return a new registration in {@code PENDING} status (not yet persisted)
   */
  public Registration registerPlayer(User player, long approvedCount, boolean alreadyRegistered) {
    if (this.status != GameStatus.OPEN) {
      throw new GameNotAvailableException(id);
    }
    if (approvedCount >= nbPlayers) {
      throw new GameFullException(id);
    }
    if (alreadyRegistered) {
      throw new AlreadyRegisteredException(id, player.getId());
    }
    // new registration starts as PENDING (default), awaiting GM/admin approval
    return Registration.builder().player(player).game(this).build();
  }
}
