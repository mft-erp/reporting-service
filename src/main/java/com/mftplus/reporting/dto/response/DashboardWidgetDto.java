package com.mftplus.reporting.dto.response;

import com.mftplus.reporting.enums.WidgetType;

import java.time.Instant;
import java.util.UUID;

public record DashboardWidgetDto(
        UUID id,

        String title,

        String metricCode,

        String sourceService,

        WidgetType type,

        Integer displayOrder,

        Instant createdAt,

        Instant lastModifiedAt

) {}
