package com.qdlc.api.controller;

import com.qdlc.api.domain.entity.User;
import com.qdlc.api.security.AuthService;
import com.qdlc.api.security.JwtUtils;
import com.qdlc.api.security.LoginDto;
import com.qdlc.api.security.LoginResponseDto;
import com.qdlc.api.security.SignUpResponseDto;
import com.qdlc.api.security.SignupDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentification endpoint.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;
  private final JwtUtils jwt;

  /**
   * Signup endpoint.
   */
  @PostMapping("/signup")
  public ResponseEntity<SignUpResponseDto> register(@RequestBody @Valid SignupDto registerUserDto) {
    User registeredUser = authService.signup(registerUserDto);

    String jwtToken = jwt.generateToken(registeredUser);

    SignUpResponseDto signUpResponse = new SignUpResponseDto(jwtToken, jwt.getExpirationTime());

    return ResponseEntity.ok(signUpResponse);
  }

  /**
   * Login endpoint.
   */
  @PostMapping("/login")
  public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid LoginDto loginUserDto) {
    User authenticatedUser = authService.authenticate(loginUserDto);

    String jwtToken = jwt.generateToken(authenticatedUser);

    LoginResponseDto loginResponse = new LoginResponseDto(jwtToken, jwt.getExpirationTime());

    return ResponseEntity.ok(loginResponse);
  }
}
