package com.mftplus.reporting.service;

import com.mftplus.reporting.exception.ReportExecutionNotFoundException;
import com.mftplus.reporting.model.ReportExecution;
import com.mftplus.reporting.repository.ReportExecutionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ReportExecutionService {

    private final ReportExecutionRepository reportExecutionRepository;

    public ReportExecutionService(ReportExecutionRepository reportExecutionRepository) {
        this.reportExecutionRepository = reportExecutionRepository;
    }

    public ReportExecution createReportExecution(ReportExecution reportExecution){
//        ReportExecution reportExecution=ReportExecution.builder()
//                .name(reportExecutionDto.name())
//                .ownerUserId(reportExecutionDto.ownerUserId())
//                .active(reportExecutionDto.active())
//                .build();
        return reportExecutionRepository.save(reportExecution);

    }

    public ReportExecution updateReportExecution(UUID id, ReportExecution reportExecution){
        ReportExecution existingReportExecution= findById(id);

        existingReportExecution.setId(id);

        existingReportExecution.setRequestedByUserId(reportExecution.getRequestedByUserId());

        existingReportExecution.setRequestedAt(reportExecution.getRequestedAt());

        existingReportExecution.setCompletedAt(reportExecution.getCompletedAt());

        existingReportExecution.setParametersJson(reportExecution.getParametersJson());

        existingReportExecution.setReportStatus(reportExecution.getReportStatus());

        existingReportExecution.setExportFormat(reportExecution.getExportFormat());

        existingReportExecution.setOutputPath(reportExecution.getOutputPath());

        existingReportExecution.setErrorMessage(reportExecution.getErrorMessage());

        return existingReportExecution;

    }

    public ReportExecution deleteReportExecutionById(UUID id){
        ReportExecution reportExecution=findById(id);
        reportExecutionRepository.deleteById(id);
        return reportExecution;

    }

    @Transactional(readOnly = true)
        public ReportExecution findById(UUID id){
        return reportExecutionRepository.findById(id)
                .orElseThrow(
                        ()->new ReportExecutionNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<ReportExecution> findAll(){
        return reportExecutionRepository.findAll();
    }
}
