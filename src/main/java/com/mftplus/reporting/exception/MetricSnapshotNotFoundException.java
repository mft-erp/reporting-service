package com.mftplus.reporting.exception;

import java.util.UUID;

public class MetricSnapshotNotFoundException extends RuntimeException {

    public MetricSnapshotNotFoundException(String message) {
        super(message);
    }

    public MetricSnapshotNotFoundException(UUID id){
        super("metricSnapshot with id"+ id + " not found");
    }
}
