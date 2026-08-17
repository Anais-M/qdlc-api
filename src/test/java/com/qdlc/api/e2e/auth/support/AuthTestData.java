package com.qdlc.api.e2e.auth.support;

import com.qdlc.api.e2e.auth.dto.LoginRequest;
import com.qdlc.api.e2e.auth.dto.SignupRequest;

public final class AuthTestData {
    private static final String DEFAULT_PASSWORD = "Password123!?";
    private static final String DEFAULT_EMAIL = "jane.smith@example.com";

    public static SignupRequest validSignup() {
        return new SignupRequest(
                DEFAULT_EMAIL,
                DEFAULT_PASSWORD,
                "Jane Smith"
        );
    }

    public static SignupRequest secondUserSignup() {
        return new SignupRequest(
                "john.doe@example.com",
                DEFAULT_PASSWORD,
                "John Doe"
        );
    }

    public static LoginRequest validLogin() {
        return new LoginRequest(
                DEFAULT_EMAIL,
                DEFAULT_PASSWORD
        );
    }

    public static LoginRequest loginWithWrongPassword() {
        return new LoginRequest(
                DEFAULT_EMAIL,
                "WrongPassword456!?"
        );
    }

    public static LoginRequest loginWithNonExistentUser() {
        return new LoginRequest(
                "nonexistent@example.com",
                DEFAULT_PASSWORD
        );
    }

    public static SignupRequest signupWithDuplicateEmail() {
        return new SignupRequest(
                "duplicate@example.com",
                DEFAULT_PASSWORD,
                "First User"
        );
    }

    public static SignupRequest signupWithDuplicateEmailSecondUser() {
        return new SignupRequest(
                "duplicate@example.com",
                DEFAULT_PASSWORD,
                "Second User"
        );
    }

}
