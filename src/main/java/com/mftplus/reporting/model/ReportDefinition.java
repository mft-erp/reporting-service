package com.mftplus.reporting.model;

import com.mftplus.reporting.enums.ReportDomain;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="report_definitions")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class ReportDefinition extends BaseEntity{

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="report_code", nullable = false, unique = true)
    private String code;

    @Column(name="description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name="report_domain", nullable = false)
    private ReportDomain type;

    @Column(name="filter_schema", columnDefinition = "TEXT")
    private String filterSchema;

    @Column(name="is_active")
    private boolean active;

    @Builder.Default
    @OneToMany(
            mappedBy = "reportDefinition",
            fetch = FetchType.LAZY
    )
    private List<ReportExecution> executions = new ArrayList<>();

}
