package com.mftplus.reporting.exception;

import java.util.UUID;

public class ReportExecutionNotFoundException extends RuntimeException {

    public ReportExecutionNotFoundException(String message) {
        super(message);
    }

    public ReportExecutionNotFoundException(UUID id){
        super("reportExecution with id"+ id + " not found");
    }
}
