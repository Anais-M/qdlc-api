package com.qdlc.api.e2e.session.support;

import static io.restassured.RestAssured.given;

import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.session.dto.SessionRequest;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

public class SessionSteps {

  private static final String ENDPOINT = "/games/{gameId}/sessions";

  private final AuthSteps auth;

  public SessionSteps(AuthSteps auth) {
    this.auth = auth;
  }

  /** Creates a session on the given game as the authenticated user. */
  public ValidatableResponse createSession(Integer gameId, SessionRequest session) {
    return auth.authenticated()
        .contentType(ContentType.JSON)
        .body(session)
        .post(ENDPOINT, gameId)
        .then();
  }

  public ValidatableResponse tryCreateSessionWithoutAuth(Integer gameId, SessionRequest session) {
    return given().contentType(ContentType.JSON).body(session).when().post(ENDPOINT, gameId).then();
  }
}
