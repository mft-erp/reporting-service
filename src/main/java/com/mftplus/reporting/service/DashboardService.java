package com.mftplus.reporting.service;

import com.mftplus.reporting.dto.PageResponse;
import com.mftplus.reporting.model.Dashboard;
import com.mftplus.reporting.exception.DashboardNotFoundException;
import com.mftplus.reporting.repository.DashboardRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    public Dashboard save(Dashboard dashboard){

        return dashboardRepository.save(dashboard);

    }

    public List<Dashboard> saveAll(List<Dashboard> dashboards){

        return dashboardRepository.saveAll(dashboards);

    }


    public Dashboard update(UUID id, Dashboard dashboard){
        Dashboard existingDashboard= findById(id);

        existingDashboard.setName(dashboard.getName());

        existingDashboard.setOwnerUserId(dashboard.getOwnerUserId());

        existingDashboard.setIsActive(dashboard.getIsActive());

        return existingDashboard;

    }

    public List<Dashboard> updateAll(List<UUID> ids, List<Dashboard> dashboards){
        List<Dashboard> existingDashboards= dashboardRepository.findAllById(ids);

        existingDashboards.stream()
                        .forEach(existingDashboard ->
                        {
                            dashboards.stream()
                                    .filter(dashboard -> dashboard.getId().equals(existingDashboard.getId()))
                                    .findFirst()
                                    .ifPresent(dashboard ->{

                                            existingDashboard.setName(dashboard.getName());

                                            existingDashboard.setOwnerUserId(dashboard.getOwnerUserId());

                                            existingDashboard.setIsActive(dashboard.getIsActive());
                                            });
                        });


        return existingDashboards;

    }

    public Dashboard patch(UUID id, Dashboard dashboard) {
        Dashboard existingDashboard= findById(id);

        existingDashboard.setName(dashboard.getName());

        existingDashboard.setOwnerUserId(dashboard.getOwnerUserId());

        existingDashboard.setIsActive(dashboard.getIsActive());

        if (dashboard.getName() != null) {
            dashboard.setName(dashboard.getName().strip());
        }

        if (dashboard.getOwnerUserId() != null) {
            dashboard.setOwnerUserId(dashboard.getOwnerUserId());
        }

        if (dashboard.getIsActive() != null) {
            dashboard.setIsActive(dashboard.getIsActive());
        }

        return existingDashboard;
    }


    public Dashboard deleteById(UUID id){
        Dashboard dashboard=findById(id);
        dashboardRepository.deleteById(id);
        return dashboard;

    }

    public void deleteAllById(List<UUID> ids){
        dashboardRepository.deleteAllById(ids);
        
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

    @Transactional(readOnly = true)
    public PageResponse<Dashboard> findAll(
            int page,
            int size,
            Boolean active
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<Dashboard> dashboards = active == null
                ? dashboardRepository.findAll(pageable)
                : dashboardRepository.findAllByIsActive(active, pageable);

        return PageResponse.from(dashboards);
    }


}
