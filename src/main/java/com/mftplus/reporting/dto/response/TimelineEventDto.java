package com.mftplus.reporting.dto.response;

import java.time.Instant;
import java.util.UUID;

public record TimelineEventDto(

        UUID id,

        UUID sourceEventId,

        String sourceService,

        String eventType,

        String entityType,

        UUID entityId,

        UUID actorUserId,

        UUID departmentId,

        String description,

        Instant occurredAt,

        Instant receivedAt,

        Instant createdAt,

        Instant lastModifiedAt

) {
}