
package com.connectly.auth.outbox.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "auth_outbox_event")
public class AuthOutboxEvent {

    @Id
    @Column(
        name = "outbox_event_id",
        nullable = false,
        updatable = false
    )
    private UUID outboxEventId;

    @Column(
        name = "event_id",
        nullable = false,
        unique = true,
        updatable = false
    )
    private UUID eventId;

    @Column(
        name = "event_type",
        nullable = false,
        length = 100,
        updatable = false
    )
    private String eventType;

    @Column(
        name = "aggregate_type",
        nullable = false,
        length = 100,
        updatable = false
    )
    private String aggregateType;

    @Column(
        name = "aggregate_id",
        nullable = false,
        updatable = false
    )
    private UUID aggregateId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(
        name = "payload",
        nullable = false,
        columnDefinition = "jsonb",
        updatable = false
    )
    private Map<String, Object> payload;

    @Enumerated(EnumType.STRING)
    @Column(
        name = "publication_status",
        nullable = false,
        length = 20
    )
    private PublicationStatus publicationStatus;

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount;

    @Column(name = "next_attempt_at", nullable = false)
    private OffsetDateTime nextAttemptAt;

    @Column(name = "claim_token")
    private UUID claimToken;

    @Column(name = "claimed_at")
    private OffsetDateTime claimedAt;

    @Column(
        name = "created_at",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private OffsetDateTime createdAt;

    @Column(name = "published_at")
    private OffsetDateTime publishedAt;

    protected AuthOutboxEvent() {
        // Required by JPA
    }

    public AuthOutboxEvent(
            UUID outboxEventId,
            UUID eventId,
            String eventType,
            String aggregateType,
            UUID aggregateId,
            Map<String, Object> payload,
            OffsetDateTime nextAttemptAt
    ) {
        this.outboxEventId = outboxEventId;
        this.eventId = eventId;
        this.eventType = eventType;
        this.aggregateType = aggregateType;
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.publicationStatus = PublicationStatus.PENDING;
        this.attemptCount = 0;
        this.nextAttemptAt = nextAttemptAt;
    }

    public UUID getOutboxEventId() {
        return outboxEventId;
    }

    public UUID getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getAggregateType() {
        return aggregateType;
    }

    public UUID getAggregateId() {
        return aggregateId;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public PublicationStatus getPublicationStatus() {
        return publicationStatus;
    }

    public int getAttemptCount() {
        return attemptCount;
    }

    public OffsetDateTime getNextAttemptAt() {
        return nextAttemptAt;
    }

    public UUID getClaimToken() {
        return claimToken;
    }

    public OffsetDateTime getClaimedAt() {
        return claimedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getPublishedAt() {
        return publishedAt;
    }
}
