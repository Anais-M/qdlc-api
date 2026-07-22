package com.qdlc.api.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Spring configuration class for authentication and security-related beans.
 *
 * <p>Provides beans to configure authentication in the application, including
 * the {@link AuthenticationManager}, {@link PasswordEncoder}, and {@link
 * AuthenticationProvider}.</p>
 *
 * <p>The class uses {@link RequiredArgsConstructor} to inject required
 * dependencies.</p>
 */
@Configuration
@RequiredArgsConstructor
public class AuthConfig {

  /**
   * Provides the {@link AuthenticationManager} used by Spring Security.
   *
   * @param config the {@link AuthenticationConfiguration} provided by Spring
   *               Security
   * @return the configured {@link AuthenticationManager}
   * @throws Exception if the AuthenticationManager cannot be retrieved
   */
  @Bean
  public AuthenticationManager authenticationManager(
          final AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
  }

  /**
   * Provides a {@link PasswordEncoder} for encoding and verifying passwords.
   *
   * <p>This implementation uses {@link BCryptPasswordEncoder} to securely hash
   * passwords.</p>
   *
   * @return a {@link PasswordEncoder} instance
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  /**
   * Provides an {@link AuthenticationProvider} that uses a {@link
   * UserDetailsService} for retrieving user details and a
   * {@link PasswordEncoder}for password verification.
   *
   * <p>This bean configures a {@link DaoAuthenticationProvider}
   * with the provided {@link UserDetailsService} and the
   * {@link #passwordEncoder()}.</p>
   *
   * @param userDetailsService the {@link UserDetailsService} used to load user
   *                           data
   * @return a configured {@link AuthenticationProvider}
   */
  @Bean
  public AuthenticationProvider authenticationProvider(
          final UserDetailsService userDetailsService) {
    DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(
            userDetailsService);
    authProvider.setPasswordEncoder(passwordEncoder());

    return authProvider;
  }
}
