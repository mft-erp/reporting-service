package com.mftplus.reporting.mapper;

import com.mftplus.reporting.dto.request.ReportExecutionRequest;
import com.mftplus.reporting.dto.response.ReportExecutionDto;
import com.mftplus.reporting.model.ReportDefinition;
import com.mftplus.reporting.model.ReportExecution;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface ReportExecutionMapper extends BaseMapper<ReportExecution, ReportExecutionRequest, ReportExecutionDto> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "reportDefinition", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    ReportExecution toEntity(ReportExecutionRequest request);

    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "createdAt",
                    "createdBy",
                    "lastModifiedAt",
                    "lastModifiedBy",
                    "deletedAt",
                    "deleted",
                    "version",
                    "reportDefinition"
            }
    )
    @Override
    ReportExecutionDto toResponse(ReportExecution entity);
}
