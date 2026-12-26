package com.mftplus.reporting.mapper;

import com.mftplus.reporting.dto.request.MetricSnapshotRequest;
import com.mftplus.reporting.dto.response.MetricSnapshotDto;
import com.mftplus.reporting.model.MetricSnapshot;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface MetricSnapshotMapper extends BaseMapper<MetricSnapshot, MetricSnapshotRequest, MetricSnapshotDto> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    MetricSnapshot toEntity(MetricSnapshotRequest request);

    @BeanMapping(
            ignoreUnmappedSourceProperties = {
                    "createdAt",
                    "createdBy",
                    "lastModifiedAt",
                    "lastModifiedBy",
                    "deletedAt",
                    "deleted",
                    "version"
            }
    )
    @Override
    MetricSnapshotDto toResponse(MetricSnapshot entity);
}
