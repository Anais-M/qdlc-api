package com.qdlc.api.identity.application;
import com.qdlc.api.identity.presentation.LoginDto;
import com.qdlc.api.identity.presentation.SignupDto;

import com.qdlc.api.identity.domain.User;
import com.qdlc.api.identity.application.UserAlreadyExistsException;
import com.qdlc.api.identity.domain.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthService {
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;

  public User signup(SignupDto dto) {
    if (userRepository.findByEmail(dto.email()).isPresent()) {
      throw new UserAlreadyExistsException("Email already used");
    }

    User user =
        User.builder()
            .fullName("test") // anais@TODO: replace this
            .email(dto.email())
            .password(passwordEncoder.encode(dto.password()))
            .build();
    return userRepository.save(user);
  }

  public User authenticate(LoginDto dto) {
    try {
      authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));
    } catch (AuthenticationException e) {
      throw new BadCredentialsException("Email ou mot de passe incorrect");
    }

    return userRepository.findByEmail(dto.email()).orElseThrow();
  }
}
