package com.qdlc.api.organisation.domain;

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
public class GameTable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private Integer maxPlayers;

  @ManyToOne
  @JoinColumn(nullable = false)
  private Organization organization;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime createdAt;

  @UpdateTimestamp private LocalDateTime updatedAt;

  @Builder.Default
  @OneToMany(mappedBy = "gameTable", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Slot> slots = new ArrayList<>();

  public static GameTable create(String name, Integer maxPlayers, Organization organization) {
    return GameTable.builder().name(name).maxPlayers(maxPlayers).organization(organization).build();
  }
}
