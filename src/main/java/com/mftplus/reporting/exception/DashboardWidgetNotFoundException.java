package com.mftplus.reporting.exception;

import java.util.UUID;

public class DashboardWidgetNotFoundException extends RuntimeException {

    public DashboardWidgetNotFoundException(String message) {
        super(message);
    }

    public DashboardWidgetNotFoundException(UUID id){
        super("dashboardWidget with id"+ id + " not found");
    }
}
