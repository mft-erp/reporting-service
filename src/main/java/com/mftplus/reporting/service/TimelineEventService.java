package com.mftplus.reporting.service;

import com.mftplus.reporting.exception.TimelineEventNotFoundException;
import com.mftplus.reporting.model.TimelineEvent;
import com.mftplus.reporting.repository.TimelineEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TimelineEventService {

    private final TimelineEventRepository timelineEventRepository;

    public TimelineEventService(TimelineEventRepository timelineEventRepository) {
        this.timelineEventRepository = timelineEventRepository;
    }

    public TimelineEvent createTimelineEvent(TimelineEvent timelineEvent){
//        TimelineEvent timelineEvent=TimelineEvent.builder()
//                .name(timelineEventDto.name())
//                .ownerUserId(timelineEventDto.ownerUserId())
//                .active(timelineEventDto.active())
//                .build();
        return timelineEventRepository.save(timelineEvent);

    }

    public TimelineEvent updateTimelineEvent(UUID id, TimelineEvent timelineEvent){
        TimelineEvent existingTimelineEvent= findById(id);

        existingTimelineEvent.setId(id);

        existingTimelineEvent.setSourceEventId(timelineEvent.getSourceEventId());

        existingTimelineEvent.setSourceService(timelineEvent.getSourceService());

        existingTimelineEvent.setEventType(timelineEvent.getEventType());

        existingTimelineEvent.setEntityType(timelineEvent.getEntityType());

        existingTimelineEvent.setEntityId(timelineEvent.getEntityId());

        existingTimelineEvent.setActorUserId(timelineEvent.getActorUserId());

        existingTimelineEvent.setDepartmentId(timelineEvent.getDepartmentId());

        existingTimelineEvent.setDescription(timelineEvent.getDescription());

        existingTimelineEvent.setOccurredAt(timelineEvent.getOccurredAt());

        existingTimelineEvent.setReceivedAt(timelineEvent.getReceivedAt());

        return existingTimelineEvent;

    }

    public TimelineEvent deleteTimelineEventById(UUID id){
        TimelineEvent timelineEvent=findById(id);
        timelineEventRepository.deleteById(id);
        return timelineEvent;

    }

    @Transactional(readOnly = true)
        public TimelineEvent findById(UUID id){
        return timelineEventRepository.findById(id)
                .orElseThrow(
                        ()->new TimelineEventNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<TimelineEvent> findAll(){
        return timelineEventRepository.findAll();
    }
}
