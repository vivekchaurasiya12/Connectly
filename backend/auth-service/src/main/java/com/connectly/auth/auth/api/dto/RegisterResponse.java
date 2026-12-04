
package com.connectly.auth.auth.api.dto;

import java.util.UUID;

public record RegisterResponse(
        UUID accountId,
        UUID userId,
        String accountStatus,
        String message
) {
}
