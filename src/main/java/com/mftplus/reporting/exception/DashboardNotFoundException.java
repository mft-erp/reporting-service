package com.mftplus.reporting.exception;

import java.util.UUID;

public class DashboardNotFoundException extends RuntimeException {

    public DashboardNotFoundException(String message) {
        super(message);
    }

    public DashboardNotFoundException(UUID id){
        super("dashboard with id"+ id + " not found");
    }
}
