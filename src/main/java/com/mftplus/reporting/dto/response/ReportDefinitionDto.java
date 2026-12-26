package com.mftplus.reporting.dto.response;

import com.mftplus.reporting.enums.ReportDomain;

import java.time.Instant;
import java.util.UUID;

public record ReportDefinitionDto(

        UUID id,

        String name,

        String code,

        String description,

        ReportDomain type,

        String filterSchema,

        boolean active,

        Instant createdAt,

        Instant lastModifiedAt
){}
