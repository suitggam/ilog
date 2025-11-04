package com.ssafy.auth.infrastructure.persistence.jpa.repository.outbox;

import com.ssafy.auth.infrastructure.persistence.jpa.entity.outbox.Outbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OutboxRepository extends JpaRepository<Outbox, UUID> {
}
