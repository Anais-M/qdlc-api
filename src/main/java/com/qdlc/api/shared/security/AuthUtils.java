package com.qdlc.api.shared.security;

import com.qdlc.api.identity.domain.User;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthUtils {
  public User getCurrentUser() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.getPrincipal() instanceof User userDetails) {
      return userDetails;
    }
    throw new AccessDeniedException("User not authenticated");
  }
}
