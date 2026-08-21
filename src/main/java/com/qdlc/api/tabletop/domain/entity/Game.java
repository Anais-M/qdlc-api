package com.qdlc.api.tabletop.domain.entity;

import com.qdlc.api.booking.domain.Registration;
import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.domain.exception.InvalidSessionException;
import com.qdlc.api.tabletop.domain.GameStatus;
import com.qdlc.api.tabletop.domain.exception.GameFullException;
import com.qdlc.api.tabletop.domain.exception.GameNotAvailableException;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.*;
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

  public static Game createPublic(
      String name, String description, Integer nbPlayers, User gameMaster, GameSystem gameSystem) {
    return Game.builder()
        .name(name)
        .description(description)
        .nbPlayers(nbPlayers)
        .gameMaster(gameMaster)
        .gameSystem(gameSystem)
        .build();
  }

  public static Game createForOrganization(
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
    if (session.getSessionStartAt().isBefore(LocalDateTime.now())) {
      throw new InvalidSessionException("La session doit être planifiée dans le futur");
    }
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
}
