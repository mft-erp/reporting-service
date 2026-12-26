package com.mftplus.reporting.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name="timeline_events",
        uniqueConstraints = @UniqueConstraint(columnNames = {"source_event_id","source_service"})
)

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class TimelineEvent extends BaseEntity{

    @Column(name="source_event_id")
    private UUID sourceEventId;

    @Column(name="source_service")
    private String sourceService;


    @Column(name="event_type")
    private String eventType;

    @Column(name="entity_type")
    private String entityType;

    @Column(name="entity_id")
    private UUID entityId;

    @Column(name="actor_user_id")
    private UUID actorUserId;

    @Column(name="department_id")
    private UUID departmentId;

    @Column(name="description")
    private String description;

    @Column(name="occurred_at")
    private Instant occurredAt;

    @Column(name="received_at")
    private Instant receivedAt;


}
