package com.mftplus.reporting.model;

import com.mftplus.reporting.enums.ExportFormat;
import com.mftplus.reporting.enums.ReportStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="report_executions")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ReportExecution extends BaseEntity{

    @Column(name="requested_by_user_id")
    private UUID requestedByUserId;

    @Column(name = "requested_at", nullable = false)
    private Instant requestedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name="parameters_json")
    private String parametersJson;

    @Enumerated(EnumType.STRING)
    @Column(name="report_status", nullable = false)
    private ReportStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name="export_format", nullable = false)
    private ExportFormat format;


    @Column(name="output_path")
    private String outputPath;

    @Column(name="error_message")
    private String errorMessage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "report_definition_id",
            nullable = false
    )
    private ReportDefinition reportDefinition;


}
