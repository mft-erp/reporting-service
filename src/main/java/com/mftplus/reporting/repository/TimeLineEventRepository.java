package com.mftplus.reporting.repository;

import com.mftplus.reporting.model.TimeLineEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TimeLineEventRepository extends JpaRepository<TimeLineEvent, UUID> {
}
