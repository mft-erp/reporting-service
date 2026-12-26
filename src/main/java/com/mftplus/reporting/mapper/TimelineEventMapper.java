package com.mftplus.reporting.mapper;

import com.mftplus.reporting.dto.request.TimelineEventRequest;
import com.mftplus.reporting.dto.response.TimelineEventDto;
import com.mftplus.reporting.model.TimelineEvent;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;


@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.ERROR
)
public interface TimelineEventMapper extends BaseMapper<TimelineEvent, TimelineEventRequest, TimelineEventDto> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedAt", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "receivedAt", ignore = true)
    TimelineEvent toEntity(TimelineEventRequest request);

    @Override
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
    TimelineEventDto toResponse(TimelineEvent entity);
}
