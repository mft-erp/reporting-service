package com.mftplus.reporting.dto.response;

import com.mftplus.reporting.enums.ExportFormat;
import com.mftplus.reporting.enums.ReportDomain;
import com.mftplus.reporting.enums.ReportStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;


public record ReportExecutionDto(

        UUID id,

        UUID requestedByUserId,

        Instant requestedAt,

        Instant completedAt,

        String parametersJson,

        ReportStatus status,

        ExportFormat format,

        String outputPath,

        String errorMessage,

        Instant createdAt,

        Instant lastModifiedAt

){}
