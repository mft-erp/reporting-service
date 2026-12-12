package com.mftplus.reporting.service;

import com.mftplus.reporting.model.DashboardWidget;
import com.mftplus.reporting.exception.DashboardWidgetNotFoundException;
import com.mftplus.reporting.repository.DashboardWidgetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class DashboardWidgetService {

    private final DashboardWidgetRepository dashboardWidgetRepository;

    public DashboardWidgetService(DashboardWidgetRepository dashboardWidgetRepository) {
        this.dashboardWidgetRepository = dashboardWidgetRepository;
    }

    public DashboardWidget createDashboardWidget(DashboardWidget dashboardWidget){

        return dashboardWidgetRepository.save(dashboardWidget);

    }

    public DashboardWidget updateDashboardWidget(UUID id,DashboardWidget dashboardWidget){
        DashboardWidget existingDashboardWidget= findById(id);

        existingDashboardWidget.setTitle(dashboardWidget.getTitle());

        existingDashboardWidget.setMetricCode(dashboardWidget.getMetricCode());

        existingDashboardWidget.setSourceService(dashboardWidget.getSourceService());

        existingDashboardWidget.setWidgetType(dashboardWidget.getWidgetType());

        existingDashboardWidget.setDisplayOrder(dashboardWidget.getDisplayOrder());


        return existingDashboardWidget;

    }

    public DashboardWidget deleteDashboardWidgetById(UUID id){
        DashboardWidget dashboardWidget=findById(id);
        dashboardWidgetRepository.deleteById(id);
        return dashboardWidget;

    }

    @Transactional(readOnly = true)
    public DashboardWidget findById(UUID id){
        return dashboardWidgetRepository.findById(id)
                .orElseThrow(
                        ()->new DashboardWidgetNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<DashboardWidget> findAll(){
        return dashboardWidgetRepository.findAll();
    }
}
