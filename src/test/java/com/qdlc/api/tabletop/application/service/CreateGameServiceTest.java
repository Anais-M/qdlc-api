package com.qdlc.api.tabletop.application.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.organisation.domain.Organization;
import com.qdlc.api.tabletop.application.GameMapper;
import com.qdlc.api.tabletop.application.SessionMapper;
import com.qdlc.api.tabletop.application.dto.CreateGameRequestDto;
import com.qdlc.api.tabletop.application.dto.GameResponseDto;
import com.qdlc.api.tabletop.application.port.out.OrganizationAccessPort;
import com.qdlc.api.tabletop.application.port.out.OrganizationLookupPort;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameSystemRepository;
import com.qdlc.api.tabletop.domain.entity.Game;
import com.qdlc.api.tabletop.domain.entity.GameSystem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

@ExtendWith(MockitoExtension.class)
class CreateGameServiceTest {

  @Mock private GameRepository gameRepository;
  @Mock private GameSystemRepository gameSystemRepository;
  @Mock private GameMapper gameMapper;
  @Mock private SessionMapper sessionMapper;
  @Mock private OrganizationAccessPort organizationAccess;
  @Mock private OrganizationLookupPort organizationLookup;

  // Mockito injecte les mocks ci-dessus via le constructeur généré par Lombok.
  @InjectMocks private CreateGameService createGameService;

  @Test
  void createPublicGame_savesGameWithoutOrganizationAndReturnsDto() {
    // Given : une partie SANS organisation (organizationId = null)
    var request = new CreateGameRequestDto("Curse of Strahd", 42L, "Gothic horror", 5, null, null);
    var gameMaster = User.builder().id(7).build();
    var expectedDto = GameResponseDto.builder().id(100L).name("Curse of Strahd").build();

    when(gameSystemRepository.getByIdOrThrow(42L)).thenReturn(mock(GameSystem.class));
    // save() renvoie l'entité qu'on lui passe (comportement d'un vrai repo)
    when(gameRepository.save(any(Game.class))).thenAnswer(invocation -> invocation.getArgument(0));
    when(gameMapper.toDto(any(Game.class))).thenReturn(expectedDto);

    // When
    GameResponseDto result = createGameService.createGame(request, gameMaster);

    // Then : le DTO mappé est renvoyé
    assertThat(result).isEqualTo(expectedDto);

    // Une partie publique ne consulte JAMAIS les droits d'organisation
    verifyNoInteractions(organizationAccess, organizationLookup);

    // On capture le Game réellement persisté pour vérifier ce qui a été construit
    ArgumentCaptor<Game> savedGame = ArgumentCaptor.forClass(Game.class);
    verify(gameRepository).save(savedGame.capture());
    assertThat(savedGame.getValue().getName()).isEqualTo("Curse of Strahd");
    assertThat(savedGame.getValue().getGameMaster()).isEqualTo(gameMaster);
    assertThat(savedGame.getValue().getOrganization()).isNull();
  }

  @Test
  void createGameForOrganization_whenUserIsNotAllowed_throwsAndSavesNothing() {
    // Given : une partie POUR une organisation (organizationId = 9), mais l'utilisateur n'a pas le
    // droit
    var request = new CreateGameRequestDto("Club night", 42L, null, 4, 9L, null);
    var gameMaster = User.builder().id(7).build();

    when(gameSystemRepository.getByIdOrThrow(42L)).thenReturn(mock(GameSystem.class));
    when(organizationAccess.canCreateGameFor(7, 9L)).thenReturn(false);

    // When / Then : le garde d'autorisation coupe court
    assertThatThrownBy(() -> createGameService.createGame(request, gameMaster))
        .isInstanceOf(AccessDeniedException.class);

    // On ne va pas plus loin : ni lecture de l'organisation, ni persistance
    verifyNoInteractions(organizationLookup);
    verify(gameRepository, never()).save(any());
  }

  @Test
  void createGameForOrganization_whenUserIsAllowed_savesGameLinkedToOrganization() {
    // Given : partie pour l'organisation 9, utilisateur autorisé
    var request = new CreateGameRequestDto("Club campaign", 42L, null, 6, 9L, null);
    var gameMaster = User.builder().id(7).build();
    var organization = mock(Organization.class);
    var expectedDto = GameResponseDto.builder().id(200L).name("Club campaign").build();

    when(gameSystemRepository.getByIdOrThrow(42L)).thenReturn(mock(GameSystem.class));
    when(organizationAccess.canCreateGameFor(7, 9L)).thenReturn(true);
    when(organizationLookup.getById(9L)).thenReturn(organization);
    when(gameRepository.save(any(Game.class))).thenAnswer(invocation -> invocation.getArgument(0));
    when(gameMapper.toDto(any(Game.class))).thenReturn(expectedDto);

    // When
    GameResponseDto result = createGameService.createGame(request, gameMaster);

    // Then : la partie persistée est bien liée à l'organisation renvoyée par le port
    assertThat(result).isEqualTo(expectedDto);
    ArgumentCaptor<Game> savedGame = ArgumentCaptor.forClass(Game.class);
    verify(gameRepository).save(savedGame.capture());
    assertThat(savedGame.getValue().getOrganization()).isEqualTo(organization);
  }
}
