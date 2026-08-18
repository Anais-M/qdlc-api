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

  @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Session> sessions = new ArrayList<>();

  @ManyToOne
  @JoinColumn(nullable = false)
  private User gameMaster;

  @ManyToMany
  @JoinTable(
      name = "user_game",
      joinColumns = @JoinColumn(name = "game_id"),
      inverseJoinColumns = @JoinColumn(name = "user_id"))
  private List<User> players = new ArrayList<>();

  @Builder.Default
  @Column(nullable = false)
  private boolean deleted = false;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  public static Game create(String name, String description, Integer nbPlayers, User gameMaster) {
    return Game.builder()
        .name(name)
        .description(description)
        .nbPlayers(nbPlayers)
        .gameMaster(gameMaster)
        .deleted(false)
        .build();
  }

  public void addSession(Session session) {
    sessions.add(session);
    session.setGame(this);
  }
}
