package com.mftplus.reporting.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(DashboardNotFoundException.class)
    public String handleDashboardNotFoundException (DashboardNotFoundException ex){
        return "Dashboard does not exist";
    }

    @ExceptionHandler(DashboardWidgetNotFoundException.class)
    public String handleDashboardWidgetNotFoundException (DashboardWidgetNotFoundException ex){
        return "Dashboard does not exist";
    }
}
