
package com.connectly.auth.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class PasswordEncoderConfigTest {

    private final PasswordEncoder passwordEncoder =
            new PasswordEncoderConfig().passwordEncoder();

    @Test
    void shouldEncodeAndMatchPassword() {

        String rawPassword = "Connectly@Secure123";

        String encodedPassword =
                passwordEncoder.encode(rawPassword);

        assertNotEquals(rawPassword, encodedPassword);
        assertTrue(encodedPassword.startsWith("$argon2id$"));

        assertTrue(
                passwordEncoder.matches(rawPassword, encodedPassword)
        );

        assertFalse(
                passwordEncoder.matches("WrongPassword123", encodedPassword)
        );
    }
}
