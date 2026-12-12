package com.mftplus.reporting.exception;

import java.util.UUID;

public class TimelineEventNotFoundException extends RuntimeException {

    public TimelineEventNotFoundException(String message) {
        super(message);
    }

    public TimelineEventNotFoundException(UUID id){
        super("timelineEvent with id"+ id + " not found");
    }
}
