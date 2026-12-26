package com.mftplus.reporting.dto.request;

import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;

public record TimelineEventRequest(

        UUID sourceEventId,

        @Size(max = 255)
        String sourceService,

        @Size(max = 255)
        String eventType,

        @Size(max = 255)
        String entityType,

        @Size(max = 255)
        UUID entityId,

        UUID actorUserId,

        UUID departmentId,

        String description,

        Instant occurredAt

) {
}