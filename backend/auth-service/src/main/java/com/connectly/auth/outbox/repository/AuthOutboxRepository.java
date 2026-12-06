
package com.connectly.auth.outbox.repository;

import com.connectly.auth.outbox.domain.AuthOutboxEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuthOutboxRepository
        extends JpaRepository<AuthOutboxEvent, UUID> {
}
