package com.mftplus.reporting.repository;

import com.mftplus.reporting.model.Dashboard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DashboardRepository extends JpaRepository<Dashboard, UUID> {
    Page<Dashboard> findAllByIsActive(Boolean isActive, Pageable pageable);
}
