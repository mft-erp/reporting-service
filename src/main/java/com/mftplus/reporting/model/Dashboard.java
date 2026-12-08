package com.mftplus.reporting.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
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

    @Column(name="name")
    private String name;

    @Column(name="owner_user_id")
    private UUID ownerUserId;

    @Column(name="is_active")
    private Boolean isActive;

    @OneToMany(
            mappedBy = "dashboard",
            orphanRemoval = true
    )
    private List<DashboardWidget> widgets = new ArrayList<>();

}
