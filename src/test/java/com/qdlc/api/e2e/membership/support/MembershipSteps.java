package com.qdlc.api.e2e.membership.support;

import com.qdlc.api.e2e.auth.support.AuthSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import java.util.Map;

/** REST calls against the membership endpoints, authenticated as the wrapped user. */
public class MembershipSteps {
  private final AuthSteps auth;

  public MembershipSteps(AuthSteps auth) {
    this.auth = auth;
  }

  public ValidatableResponse join(Long orgId) {
    return auth.authenticated().when().post("/organizations/{orgId}/memberships", orgId).then();
  }

  public ValidatableResponse list(Long orgId) {
    return auth.authenticated().when().get("/organizations/{orgId}/memberships", orgId).then();
  }

  public ValidatableResponse approve(Long membershipId) {
    return auth.authenticated().when().post("/memberships/{id}/approve", membershipId).then();
  }

  public ValidatableResponse reject(Long membershipId) {
    return auth.authenticated().when().post("/memberships/{id}/reject", membershipId).then();
  }

  public ValidatableResponse revoke(Long membershipId, String reason) {
    return auth.authenticated()
        .contentType(ContentType.JSON)
        .body(Map.of("reason", reason))
        .when()
        .post("/memberships/{id}/revoke", membershipId)
        .then();
  }

  public ValidatableResponse cancel(Long membershipId) {
    return auth.authenticated().when().post("/memberships/{id}/cancel", membershipId).then();
  }
}
