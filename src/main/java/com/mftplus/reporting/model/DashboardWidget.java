package com.mftplus.reporting.model;

import com.mftplus.reporting.enums.WidgetType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name="dashboard_widgets")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class DashboardWidget extends BaseEntity{

    @Column(name="title" , nullable = false)
    private String title;

    @Column(name="metric_code" , nullable = false)
    private String metricCode;

    @Column(name="source_service" , nullable = false)
    private String sourceService;

    @Enumerated(EnumType.STRING)
    @Column(name="widget_type" , nullable = false)
    private WidgetType type;

    @Column(name="display_order" , nullable = false)
    private Integer displayOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "dashboard_id",
            nullable = false
    )
    private Dashboard dashboard ;

}
