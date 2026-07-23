package com.qdlc.api.e2e.auth;

import com.qdlc.api.e2e.BaseE2ETest;
import com.qdlc.api.e2e.auth.dto.LoginResponse;
import com.qdlc.api.e2e.auth.dto.SignupResponse;
import com.qdlc.api.e2e.auth.support.AuthSteps;
import com.qdlc.api.e2e.auth.support.AuthTestData;
import com.qdlc.api.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

class AuthControllerE2ETest extends BaseE2ETest {

    @Autowired
    private UserRepository userRepository;

    private AuthSteps auth;

    @BeforeEach
    void setup() {
        auth = new AuthSteps();
    }

    @AfterEach
    void cleanUp() {
        userRepository.deleteAll();
    }

    @Test
    void shouldRegisterNewUser() {
        SignupResponse response = auth.signup(AuthTestData.validSignup())
                .statusCode(200)
                .extract()
                .as(SignupResponse.class);

        assertThat(response.token()).isNotBlank();
        assertThat(response.expiresIn()).isPositive();
    }

    @Test
    void shouldLoginWithValidCredentials() {
        auth.signup(AuthTestData.validSignup());

        LoginResponse response = auth.login(AuthTestData.validLogin())
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);

        assertThat(response.token()).isNotBlank();
        assertThat(response.expiresIn()).isPositive();
    }

    @Test
    void shouldFailLoginWithInvalidPassword() {
        auth.signup(AuthTestData.validSignup());
        auth.tryLogin(AuthTestData.loginWithWrongPassword())
           .statusCode(401);
    }

    @Test
    void shouldFailLoginWithNonExistentUser() {
        auth.tryLogin(AuthTestData.loginWithNonExistentUser()).statusCode(401);
    }

    @Test
    void shouldFailSignupWithDuplicateEmail() {
        auth.signup(AuthTestData.signupWithDuplicateEmail()).statusCode(200);
        auth.signup(AuthTestData.signupWithDuplicateEmailSecondUser()).statusCode(409);
    }
}
