package com.mftplus.reporting.model;

import com.mftplus.reporting.enums.ReportType;
import jakarta.persistence.*;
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

    @Column(name="report_code", nullable = false)
    private String code;

    @Column(name="description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name="report_type")
    private ReportType type;

    @Column(name="filter_schema")
    private String filterSchema;

    @Column(name="is_active")
    private Boolean active;

    @OneToMany(
            mappedBy = "reportDefinition",
            fetch = FetchType.LAZY
    )
    private List<ReportExecution> executions = new ArrayList<>();

}
