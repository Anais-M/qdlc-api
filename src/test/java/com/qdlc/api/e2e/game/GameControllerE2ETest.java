package com.qdlc.api.e2e.game;

import com.qdlc.api.e2e.BaseE2ETest;
import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.auth.support.AuthTestData;
import com.qdlc.api.e2e.game.dto.GameResponse;
import com.qdlc.api.e2e.game.support.GameSteps;
import com.qdlc.api.e2e.game.support.GameTestData;
import com.qdlc.api.repository.GameRepository;
import com.qdlc.api.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static com.qdlc.api.e2e.assertion.RecursiveComparisonHelper.withoutId;
import static org.assertj.core.api.Assertions.assertThat;

class GameControllerE2ETest extends BaseE2ETest {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GameRepository gameRepository;

    private GameSteps gameSteps;

    @BeforeEach
    void setup() {
        AuthSteps auth = new AuthSteps();
        auth.signupAndLogin(AuthTestData.validSignup());
        gameSteps = new GameSteps(auth);
    }

    @AfterEach
    void cleanUp() {
        gameRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void shouldCreateGame() {
        GameResponse response = gameSteps.createGame(GameTestData.testGame())
                .statusCode(201)
                .extract()
                .as(GameResponse.class);

        assertThat(response.id()).isNotNull();
        assertThat(response)
                .usingRecursiveComparison(withoutId())
                .isEqualTo(GameTestData.testGame());
    }

    @Test
    void shouldFailCreateGameWithoutAuth() {
        gameSteps.tryCreateGameWithoutAuth(GameTestData.testGame()).statusCode(403);
    }

    @Test
    void shouldFailCreateGameWithInvalidData() {
        gameSteps.createGame(GameTestData.invalidGame()).statusCode(400);
    }

    @Test
    void shouldGetAllGames() {
        // Create a game first
        gameSteps.createGame(GameTestData.testGame()).statusCode(201);
        // Get all games
        List<GameResponse> games = gameSteps.getAllGames()
                .statusCode(200)
                .extract()
                .body()
                .jsonPath()
                .getList(".", GameResponse.class);

        assertThat(games)
                .isNotEmpty()
                .anySatisfy(game ->
                        assertThat(game)
                                .usingRecursiveComparison(withoutId())
                                .isEqualTo(GameTestData.testGame())
                );
    }

    @Test
    void shouldGetGameById() {
        Integer gameId = gameSteps.createGame(GameTestData.specificGame())
                .statusCode(201)
                .extract()
                .path("id");

        GameResponse response = gameSteps.getGame(gameId)
                .statusCode(200)
                .extract()
                .as(GameResponse.class);

        assertThat(response.id()).isEqualTo(gameId);

        assertThat(response)
                .usingRecursiveComparison(withoutId())
                .isEqualTo(GameTestData.specificGame());
    }

    @Test
    void shouldFailGetNonExistentGame() {
        gameSteps.getGame(99999).statusCode(404);
    }

    @Test
    void shouldUpdateGame() {
        // Create a game first
        Integer gameId = gameSteps.createGame(GameTestData.originalGame())
                .statusCode(201)
                .extract()
                .path("id");

        GameResponse response = gameSteps.updateGame(gameId, GameTestData.updatedGame())
                .statusCode(200)
                .extract()
                .as(GameResponse.class);

        assertThat(response.id()).isEqualTo(gameId);

        assertThat(response)
                .usingRecursiveComparison(withoutId())
                .isEqualTo(GameTestData.updatedGame());

    }

    @Test
    void shouldFailUpdateGameWithoutAuth() {
        gameSteps.tryUpdateGameWithoutAuth(1, GameTestData.testGame()).statusCode(403);
    }

    @Test
    void shouldDeleteGame() {
        // Create a game first
        Integer gameId = gameSteps.createGame(GameTestData.originalGame())
                .statusCode(201)
                .extract()
                .path("id");
        // Delete the game
        gameSteps.deleteGame(gameId).statusCode(200);
        // Verify it's deleted
        gameSteps.getGame(gameId).statusCode(404);
    }

    @Test
    void shouldFailUpdateGameCreatedByOtherUser() {
        Integer gameId = gameSteps.createGame(GameTestData.originalGame())
                .statusCode(201)
                .extract()
                .path("id");

        GameSteps otherUserSteps = otherUserSteps();

        otherUserSteps.updateGame(gameId, GameTestData.updatedGame()).statusCode(403);

        // The game must remain unchanged for its owner
        GameResponse response = gameSteps.getGame(gameId)
                .statusCode(200)
                .extract()
                .as(GameResponse.class);
        assertThat(response)
                .usingRecursiveComparison(withoutId())
                .isEqualTo(GameTestData.originalGame());
    }

    @Test
    void shouldFailDeleteGameCreatedByOtherUser() {
        Integer gameId = gameSteps.createGame(GameTestData.originalGame())
                .statusCode(201)
                .extract()
                .path("id");

        GameSteps otherUserSteps = otherUserSteps();

        otherUserSteps.deleteGame(gameId).statusCode(403);

        // The game must still exist for its owner
        gameSteps.getGame(gameId).statusCode(200);
    }

    private GameSteps otherUserSteps() {
        AuthSteps otherAuth = new AuthSteps();
        otherAuth.signupAndLogin(AuthTestData.secondUserSignup());
        return new GameSteps(otherAuth);
    }

    @Test
    void shouldFailDeleteGameWithoutAuth() {
        gameSteps.tryDeleteGameWithoutAuth(1).statusCode(403);
    }

    @Test
    void shouldFailDeleteNonExistentGame() {
        gameSteps.deleteGame(99999).statusCode(404);
    }
}
