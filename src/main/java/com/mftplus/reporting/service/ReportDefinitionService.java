package com.mftplus.reporting.service;

import com.mftplus.reporting.exception.ReportDefinitionNotFoundException;
import com.mftplus.reporting.model.ReportDefinition;
import com.mftplus.reporting.repository.ReportDefinitionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ReportDefinitionService {

    private final ReportDefinitionRepository reportDefinitionRepository;

    public ReportDefinitionService(ReportDefinitionRepository reportDefinitionRepository) {
        this.reportDefinitionRepository = reportDefinitionRepository;
    }

    public ReportDefinition createReportDefinition(ReportDefinition reportDefinition){
//        ReportDefinition reportDefinition=ReportDefinition.builder()
//                .name(reportDefinitionDto.name())
//                .ownerUserId(reportDefinitionDto.ownerUserId())
//                .active(reportDefinitionDto.active())
//                .build();
        return reportDefinitionRepository.save(reportDefinition);

    }

    public ReportDefinition updateReportDefinition(UUID id, ReportDefinition reportDefinition){
        ReportDefinition existingReportDefinition= findById(id);

        existingReportDefinition.setId(id);

        existingReportDefinition.setName(reportDefinition.getName());

        existingReportDefinition.setReportCode(reportDefinition.getReportCode());

        existingReportDefinition.setReportType(reportDefinition.getReportType());

        existingReportDefinition.setFilterSchema(reportDefinition.getFilterSchema());

        existingReportDefinition.setIsActive(reportDefinition.getIsActive());

        return existingReportDefinition;
    }

    public ReportDefinition deleteReportDefinitionById(UUID id){
        ReportDefinition reportDefinition=findById(id);
        reportDefinitionRepository.deleteById(id);
        return reportDefinition;

    }

    @Transactional(readOnly = true)
        public ReportDefinition findById(UUID id){
        return reportDefinitionRepository.findById(id)
                .orElseThrow(
                        ()->new ReportDefinitionNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<ReportDefinition> findAll(){
        return reportDefinitionRepository.findAll();
    }
}
