package com.connectly.auth.credential.repository;

import com.connectly.auth.credential.domain.PasswordCredential;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PasswordCredentialRepository
        extends JpaRepository<PasswordCredential, UUID> {

    Optional<PasswordCredential> findByAccountId(UUID accountId);
}
