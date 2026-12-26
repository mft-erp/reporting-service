package com.mftplus.reporting.dto.response;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record MetricSnapshotDto(
        UUID id,

        String metricCode,

        String sourceService,

        BigDecimal value,

        String unit,

        Instant collectedAt,

        Instant createdAt,

        Instant lastModifiedAt
){}
