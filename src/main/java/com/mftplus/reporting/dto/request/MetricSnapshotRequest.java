package com.mftplus.reporting.dto.request;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;

public record MetricSnapshotRequest(

        @Digits(integer = 15, fraction = 4)
        BigDecimal value,

        @Size(max = 255)
        String metricCode,

        @Size(max = 255)
        String sourceService,

        @Size(max = 255)
        String unit,

        Instant collectedAt

){}
