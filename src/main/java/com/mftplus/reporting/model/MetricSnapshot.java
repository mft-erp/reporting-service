package com.mftplus.reporting.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name="metric_snapshots")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class MetricSnapshot extends BaseEntity{

    @Column(name="metric_code")
    private String metricCode;

    @Column(name="source_service")
    private String sourceService;

    @Column(name="metric_value")
    private BigDecimal metricValue;

    @Column(name="metric_unit")
    private String metricUnit;

    @Column(name="collected_at")
    private Instant collectedAt;

}
