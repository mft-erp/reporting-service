package com.mftplus.reporting.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {



    // ========================================
    // 404 - Not Found
    // ========================================
    @ExceptionHandler(DashboardNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleDashboardNotFoundException (DashboardNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "Dashboard not found",
                ex.getMessage(),
                "DASBOARD_NOT_FOUND"
                    
                
        );
    }

    @ExceptionHandler(DashboardWidgetNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleDashboardWidgetNotFoundException (DashboardWidgetNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "DashboardWidget not found",
                ex.getMessage(),
                "DASBOARDWDIGET_NOT_FOUND"


        );
    }

    @ExceptionHandler(MetricSnapshotNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleMetricSnapshotNotFoundException (MetricSnapshotNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "MetricSnapshot not found",
                ex.getMessage(),
                "METRICSNAPSHOT_NOT_FOUND"


        );
    }

    @ExceptionHandler(TimelineEventNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleTimelineEventNotFoundException (TimelineEventNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "TimelineEvent not found",
                ex.getMessage(),
                "TIMELINEEVENT_NOT_FOUND"


        );
    }

    @ExceptionHandler(ReportDefinitionNotFoundException.class)
    public ResponseEntity<ProblemDetail> reportDefinitionNotFoundException (ReportDefinitionNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "ReportDefinition not found",
                ex.getMessage(),
                "REPORTDEFINITION_NOT_FOUND"


        );
    }

    @ExceptionHandler(ReportExecutionNotFoundException.class)
    public ResponseEntity<ProblemDetail> reportExecutionNotFoundException (ReportExecutionNotFoundException ex){
        return buildResponse(
                HttpStatus.NOT_FOUND,
                "ReportExecution not found",
                ex.getMessage(),
                "REPORTEXECUTION_NOT_FOUND"


        );
    }

    // ========================================
    // 409 - Database Constraint Violation
    // ========================================

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleDataIntegrity(
            DataIntegrityViolationException ex
    ) {

        logger.warn("Database integrity constraint violated");

        return buildResponse(
                HttpStatus.CONFLICT,
                "Data conflict",
                "The operation violates a database constraint",
                "DATA_CONFLICT"
        );
    }


    // ========================================
    // 400 - Request Body Validation
    // ========================================

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(

            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request

    ) {

        List<Violation> errors = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> new Violation(
                        error instanceof FieldError fieldError
                                ? fieldError.getField()
                                : error.getObjectName(),
                        error.getDefaultMessage()
                ))
                .toList();

        ProblemDetail problem = createProblem(
                status,
                "Validation failed",
                "One or more fields are invalid",
                "VALIDATION_FAILED"
        );

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }


    // ========================================
    // 400 - PathVariable / RequestParam Validation
    // ========================================

    @Override
    protected ResponseEntity<Object> handleHandlerMethodValidationException(

            HandlerMethodValidationException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request

    ) {

        if (ex.isForReturnValue()) {

            return handleExceptionInternal(
                    ex, null, headers, status, request
            );
        }

        List<Violation> errors = new ArrayList<>();

        for (var result : ex.getParameterValidationResults()) {

            String parameterName =
                    result.getMethodParameter().getParameterName();

            if (parameterName == null) {
                parameterName = "arg" +
                        result.getMethodParameter().getParameterIndex();
            }

            for (var error : result.getResolvableErrors()) {

                String field = error instanceof FieldError fieldError
                        ? fieldError.getField()
                        : parameterName;

                errors.add(
                        new Violation(field, error.getDefaultMessage())
                );
            }
        }

        ProblemDetail problem = createProblem(
                status,
                "Validation failed",
                "One or more request parameters are invalid",
                "VALIDATION_FAILED"
        );

        problem.setProperty("errors", errors);

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }


    // ========================================
    // 400 - Invalid JSON
    // ========================================

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(

            HttpMessageNotReadableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request

    ) {

        ProblemDetail problem = createProblem(
                status,
                "Invalid request body",
                "Request body is missing, malformed or contains invalid data",
                "INVALID_REQUEST_BODY"
        );

        return handleExceptionInternal(
                ex, problem, headers, status, request
        );
    }


    // ========================================
    // 500 - Unexpected Exceptions
    // ========================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(
            Exception ex
    ) {

        logger.error("Unexpected server error", ex);

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal server error",
                "An unexpected error occurred",
                "INTERNAL_ERROR"
        );
    }


    // Hide details of internal Spring MVC errors

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(

            Exception ex,
            Object body,
            HttpHeaders headers,
            HttpStatusCode statusCode,
            WebRequest request

    ) {

        if (statusCode.is5xxServerError()) {

            logger.error("Internal MVC error", ex);

            body = createProblem(
                    statusCode,
                    "Internal server error",
                    "An unexpected server error occurred",
                    "INTERNAL_ERROR"
            );
        }

        return super.handleExceptionInternal(
                ex, body, headers, statusCode, request
        );
    }

    // ========================================
    // HELPER METHODS
    // ========================================

    private ProblemDetail createProblem(

            HttpStatusCode status,
            String title,
            String detail,
            String code

    ) {

        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(status, detail);

        problem.setTitle(title);
        problem.setProperty("code", code);

        return problem;
    }

    private ResponseEntity<ProblemDetail> buildResponse(

            HttpStatus status,
            String title,
            String detail,
            String code

    ) {

        ProblemDetail problem = createProblem(
                status, title, detail, code
        );

        return ResponseEntity
                .status(status)
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }
    public record Violation(
            String field,
            String message
    ) {
    }
}
