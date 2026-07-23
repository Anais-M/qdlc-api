package com.qdlc.api.e2e.auth.support;

import com.qdlc.api.e2e.auth.dto.LoginRequest;
import com.qdlc.api.e2e.auth.dto.SignupRequest;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class AuthSteps {

    private String jwtToken;

    public void signupAndLogin(SignupRequest request) {
        jwtToken = given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/auth/signup")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    public ValidatableResponse signup(SignupRequest request) {
        return given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/auth/signup")
                .then();
    }

    public ValidatableResponse login(LoginRequest request) {
        ValidatableResponse response =
                given()
                        .contentType(ContentType.JSON)
                        .body(request)
                        .when()
                        .post("/auth/login")
                        .then();

        jwtToken = response.extract().path("token");

        return response;
    }

    /*
     * Login pour tester les échecs (401/403)
     */
    public ValidatableResponse tryLogin(LoginRequest request) {
        return given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/auth/login")
                .then();
    }

    public RequestSpecification authenticated() {
        return given().auth().oauth2(jwtToken);
    }
}
