package com.mftplus.reporting.dto.request;

import com.mftplus.reporting.enums.ExportFormat;
import com.mftplus.reporting.enums.ReportStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;


public record ReportExecutionRequest(

        UUID requestedByUserId,

        @NotNull
        Instant requestedAt,


        Instant completedAt,

        @Size(max = 255)
        String parametersJson,

        @NotNull
        @Size(max = 255)
        ReportStatus status,

        @NotNull
        @Size(max = 255)
        ExportFormat format,

        @Size(max = 255)
        String outputPath,

        @Size(max = 255)
        String errorMessage
){}
