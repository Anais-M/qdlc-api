package com.qdlc.api.e2e.session;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import com.qdlc.api.e2e.BaseE2ETest;
import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.auth.support.AuthTestData;
import com.qdlc.api.e2e.game.support.GameSteps;
import com.qdlc.api.e2e.game.support.GameTestData;
import com.qdlc.api.e2e.session.support.SessionSteps;
import com.qdlc.api.e2e.session.support.SessionTestData;
import com.qdlc.api.tabletop.domain.GameRepository;
import com.qdlc.api.tabletop.domain.GameSystemRepository;
import com.qdlc.api.identity.domain.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class SessionControllerE2ETest extends BaseE2ETest {

  @Autowired private UserRepository userRepository;
  @Autowired private GameRepository gameRepository;
  @Autowired private GameSystemRepository gameSystemRepository;

  private GameSteps gameSteps;
  private SessionSteps sessionSteps;
  private Long systemId;

  @BeforeEach
  void setup() {
    AuthSteps auth = new AuthSteps();
    auth.signupAndLogin(AuthTestData.validSignup());
    gameSteps = new GameSteps(auth);
    sessionSteps = new SessionSteps(auth);
    systemId = gameSystemRepository.findByName("Autre").orElseThrow().getId();
  }

  @AfterEach
  void cleanUp() {
    gameRepository.deleteAll();
    userRepository.deleteAll();
  }

  @Test
  void shouldCreateSession() {
    Integer gameId = createGame();

    sessionSteps
        .createSession(gameId, SessionTestData.futureSession())
        .statusCode(201)
        .body("id", notNullValue())
        .body("location", equalTo(SessionTestData.LOCATION));
  }

  @Test
  void shouldFailCreateSessionWhenNotOwner() {
    Integer gameId = createGame();

    SessionSteps otherUser = otherUserSessionSteps();
    otherUser.createSession(gameId, SessionTestData.futureSession()).statusCode(403);
  }

  @Test
  void shouldFailCreateSessionInThePast() {
    Integer gameId = createGame();

    sessionSteps.createSession(gameId, SessionTestData.pastSession()).statusCode(400);
  }

  @Test
  void shouldFailCreateSessionWithInvalidData() {
    Integer gameId = createGame();

    sessionSteps.createSession(gameId, SessionTestData.invalidSession()).statusCode(400);
  }

  @Test
  void shouldFailCreateSessionWithoutAuth() {
    Integer gameId = createGame();

    sessionSteps
        .tryCreateSessionWithoutAuth(gameId, SessionTestData.futureSession())
        .statusCode(403);
  }

  @Test
  void shouldFailCreateSessionOnNonExistentGame() {
    sessionSteps.createSession(99999, SessionTestData.futureSession()).statusCode(404);
  }

  private Integer createGame() {
    return gameSteps
        .createGame(GameTestData.testGame(systemId))
        .statusCode(201)
        .extract()
        .path("id");
  }

  private SessionSteps otherUserSessionSteps() {
    AuthSteps otherAuth = new AuthSteps();
    otherAuth.signupAndLogin(AuthTestData.secondUserSignup());
    return new SessionSteps(otherAuth);
  }
}
