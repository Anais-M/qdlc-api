package com.qdlc.api.e2e.game.support;

import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.game.dto.GameRequest;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class GameSteps {
    private final AuthSteps auth;
    private final String ENDPOINT = "/games";

    public GameSteps(AuthSteps auth) {
        this.auth = auth;
    }

    /**
     * Crée un jeu
     */
    public ValidatableResponse createGame(GameRequest game) {
        return auth.authenticated()
                .contentType(ContentType.JSON)
                .body(game)
                .post(ENDPOINT)
                .then();
    }

    public ValidatableResponse tryCreateGameWithoutAuth(GameRequest game) {
        return given()
                .contentType(ContentType.JSON)
                .body(game)
                .when()
                .post(ENDPOINT)
                .then();
    }

    /**
     * Met à jour un jeu existant
     */
    public ValidatableResponse updateGame(Integer gameId, GameRequest game) {
        return auth.authenticated()
                .contentType(ContentType.JSON)
                .body(game)
                .put(ENDPOINT + "/{id}", gameId)
                .then();
    }

    public ValidatableResponse tryUpdateGameWithoutAuth(Integer gameId, GameRequest game) {
        return given()
                .contentType(ContentType.JSON)
                .body(game)
                .when()
                .put(ENDPOINT + "/{id}", gameId)
                .then();
    }

    /**
     * Supprime un jeu existant
     */
    public ValidatableResponse deleteGame(Integer gameId) {
        return auth.authenticated()
                .when()
                .delete(ENDPOINT + "/{id}", gameId)
                .then();
    }

    public ValidatableResponse tryDeleteGameWithoutAuth(Integer gameId) {
        return given()
                .when()
                .delete(ENDPOINT + "/{id}", gameId)
                .then();
    }

    /**
     * Essaye de récupérer un jeu et retourne la réponse brute
     */
    public ValidatableResponse getGame(Integer gameId) {
        return auth.authenticated()
                .when()
                .get(ENDPOINT + "/{id}", gameId)
                .then();
    }

    /**
     * Récupère tous les jeux
     */
    public ValidatableResponse getAllGames() {
        return auth.authenticated()
                .when()
                .get(ENDPOINT)
                .then();
    }
}
