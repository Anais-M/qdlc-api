package com.qdlc.api.tabletop.domain;

import com.qdlc.api.tabletop.domain.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {}
