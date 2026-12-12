package com.mftplus.reporting.service;

import com.mftplus.reporting.model.Dashboard;
import com.mftplus.reporting.exception.DashboardNotFoundException;
import com.mftplus.reporting.repository.DashboardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class DashboardService {

    private final DashboardRepository dashboardRepository;

    public DashboardService(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    public Dashboard createDashboard(Dashboard dashboard){
//        Dashboard dashboard=Dashboard.builder()
//                .name(dashboardDto.name())
//                .ownerUserId(dashboardDto.ownerUserId())
//                .active(dashboardDto.active())
//                .build();
        return dashboardRepository.save(dashboard);

    }

    public Dashboard updateDashboard(UUID id, Dashboard dashboard){
        Dashboard existingDashboard= findById(id);

        existingDashboard.setId(id);

        existingDashboard.setName(dashboard.getName());

        existingDashboard.setOwnerUserId(dashboard.getOwnerUserId());

        existingDashboard.setIsActive(dashboard.getIsActive());

        return existingDashboard;

    }

    public Dashboard deleteDashboardById(UUID id){
        Dashboard dashboard=findById(id);
        dashboardRepository.deleteById(id);
        return dashboard;

    }

    @Transactional(readOnly = true)
        public Dashboard findById(UUID id){
        return dashboardRepository.findById(id)
                .orElseThrow(
                        ()->new DashboardNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<Dashboard> findAll(){
        return dashboardRepository.findAll();
    }
}
