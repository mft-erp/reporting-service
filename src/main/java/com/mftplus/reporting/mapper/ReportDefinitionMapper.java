package com.mftplus.reporting.mapper;

import com.mftplus.reporting.dto.request.DashboardWidgetRequest;
import com.mftplus.reporting.dto.request.ReportDefinitionRequest;
import com.mftplus.reporting.dto.response.DashboardWidgetDto;
import com.mftplus.reporting.dto.response.ReportDefinitionDto;
import com.mftplus.reporting.model.DashboardWidget;
import com.mftplus.reporting.model.ReportDefinition;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ReportDefinitionMapper extends BaseMapper<ReportDefinition, ReportDefinitionRequest, ReportDefinitionDto> {


    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "executions", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    ReportDefinition toEntity(ReportDefinitionRequest request);

    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "createdAt",
                    "createdBy",
                    "lastModifiedAt",
                    "lastModifiedBy",
                    "deletedAt",
                    "deleted",
                    "version",
                    "executions"
            }
    )
    @Override
    ReportDefinitionDto toResponse(ReportDefinition entity);
}
