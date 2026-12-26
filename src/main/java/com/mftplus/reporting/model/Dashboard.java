package com.mftplus.reporting.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="dashboards")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Dashboard extends BaseEntity{

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="owner_user_id", nullable = false)
    private UUID ownerUserId;

    @Builder.Default
    @Column(name="is_active")
    private boolean active = true;

    @Builder.Default
    @OneToMany(
            mappedBy = "dashboard",
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<DashboardWidget> widgets = new ArrayList<>();

}
