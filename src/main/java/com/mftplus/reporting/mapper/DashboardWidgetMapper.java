package com.mftplus.reporting.mapper;

import com.mftplus.reporting.dto.request.DashboardRequest;
import com.mftplus.reporting.dto.request.DashboardWidgetRequest;
import com.mftplus.reporting.dto.response.DashboardDto;
import com.mftplus.reporting.dto.response.DashboardWidgetDto;
import com.mftplus.reporting.model.Dashboard;
import com.mftplus.reporting.model.DashboardWidget;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface DashboardWidgetMapper extends BaseMapper<DashboardWidget, DashboardWidgetRequest,DashboardWidgetDto> {


    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dashboard", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    DashboardWidget toEntity(DashboardWidgetRequest request);

    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "createdAt",
                    "createdBy",
                    "lastModifiedAt",
                    "lastModifiedBy",
                    "deletedAt",
                    "deleted",
                    "version",
                    "dashboard"
            }
    )
    @Override
    DashboardWidgetDto toResponse(DashboardWidget entity);
}
