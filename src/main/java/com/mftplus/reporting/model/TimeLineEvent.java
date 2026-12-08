package com.mftplus.reporting.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="timeline_events")

@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class TimeLineEvent extends BaseEntity{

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
