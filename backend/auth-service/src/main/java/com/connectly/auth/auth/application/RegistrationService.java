
package com.connectly.auth.auth.application;

import com.connectly.auth.account.domain.Account;
import com.connectly.auth.account.domain.AccountStatus;
import com.connectly.auth.account.repository.AccountRepository;
import com.connectly.auth.auth.api.dto.RegisterRequest;
import com.connectly.auth.auth.api.dto.RegisterResponse;
import com.connectly.auth.credential.domain.PasswordCredential;
import com.connectly.auth.credential.repository.PasswordCredentialRepository;
import com.connectly.auth.exception.AccountAlreadyExistsException;
import com.connectly.auth.outbox.domain.AuthOutboxEvent;
import com.connectly.auth.outbox.repository.AuthOutboxRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.UUID;

@Service
public class RegistrationService {

    private final AccountRepository accountRepository;
    private final PasswordCredentialRepository credentialRepository;
    private final AuthOutboxRepository outboxRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(
            AccountRepository accountRepository,
            PasswordCredentialRepository credentialRepository,
            AuthOutboxRepository outboxRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.accountRepository = accountRepository;
        this.credentialRepository = credentialRepository;
        this.outboxRepository = outboxRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String normalizedIdentifier =
                request.loginIdentifier().trim().toLowerCase(java.util.Locale.ROOT);

       if (accountRepository.existsByLoginIdentifier(normalizedIdentifier)) {
    throw new AccountAlreadyExistsException();
}

        UUID accountId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID credentialId = UUID.randomUUID();
        UUID outboxEventId = UUID.randomUUID();
        UUID eventId = UUID.randomUUID();

        String passwordHash =
                passwordEncoder.encode(request.password());

        Account account = new Account(
                accountId,
                userId,
                normalizedIdentifier,
                AccountStatus.ACTIVE
        );

        PasswordCredential credential = new PasswordCredential(
                credentialId,
                accountId,
                passwordHash
        );

        Map<String, Object> payload = Map.of(
                "userId", userId.toString(),
                "displayName", request.displayName()
        );

        AuthOutboxEvent outboxEvent = new AuthOutboxEvent(
                outboxEventId,
                eventId,
                "UserRegistered",
                "account",
                accountId,
                payload,
                OffsetDateTime.now(ZoneOffset.UTC)
        );

        accountRepository.save(account);
        credentialRepository.save(credential);
        outboxRepository.save(outboxEvent);

        return new RegisterResponse(
                accountId,
                userId,
                AccountStatus.ACTIVE.name(),
                "Account registered successfully"
        );
    }
}
