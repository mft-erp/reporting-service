package com.mftplus.reporting.dto.response;

import java.time.Instant;
import java.util.UUID;

public record DashboardDto(
        UUID id,

        String name,

        UUID ownerUserId,

        boolean active,

        Instant createdAt,

        Instant lastModifiedAt

) {}
