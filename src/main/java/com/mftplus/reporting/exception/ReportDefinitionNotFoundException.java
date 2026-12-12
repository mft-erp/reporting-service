package com.mftplus.reporting.exception;

import java.util.UUID;

public class ReportDefinitionNotFoundException extends RuntimeException {

    public ReportDefinitionNotFoundException(String message) {
        super(message);
    }

    public ReportDefinitionNotFoundException(UUID id){
        super("reportDefinition with id"+ id + " not found");
    }
}
