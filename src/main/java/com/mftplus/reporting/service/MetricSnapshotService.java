package com.mftplus.reporting.service;

import com.mftplus.reporting.exception.MetricSnapshotNotFoundException;
import com.mftplus.reporting.model.MetricSnapshot;
import com.mftplus.reporting.repository.MetricSnapshotRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class MetricSnapshotService {

    private final MetricSnapshotRepository metricSnapshotRepository;

    public MetricSnapshotService(MetricSnapshotRepository metricSnapshotRepository) {
        this.metricSnapshotRepository = metricSnapshotRepository;
    }

    public MetricSnapshot createMetricSnapshot(MetricSnapshot metricSnapshot){
//        MetricSnapshot metricSnapshot=MetricSnapshot.builder()
//                .name(metricSnapshotDto.name())
//                .ownerUserId(metricSnapshotDto.ownerUserId())
//                .active(metricSnapshotDto.active())
//                .build();
        return metricSnapshotRepository.save(metricSnapshot);

    }

    public MetricSnapshot updateMetricSnapshot(UUID id, MetricSnapshot metricSnapshot){
        MetricSnapshot existingMetricSnapshot= findById(id);

        existingMetricSnapshot.setId(id);

        existingMetricSnapshot.setMetricCode(metricSnapshot.getMetricCode());

        existingMetricSnapshot.setSourceService(metricSnapshot.getSourceService());

        existingMetricSnapshot.setMetricValue(metricSnapshot.getMetricValue());

        existingMetricSnapshot.setMetricUnit(metricSnapshot.getMetricUnit());

        existingMetricSnapshot.setCollectedAt(metricSnapshot.getCollectedAt());



        return existingMetricSnapshot;

    }

    public MetricSnapshot deleteMetricSnapshotById(UUID id){
        MetricSnapshot metricSnapshot=findById(id);
        metricSnapshotRepository.deleteById(id);
        return metricSnapshot;

    }

    @Transactional(readOnly = true)
        public MetricSnapshot findById(UUID id){
        return metricSnapshotRepository.findById(id)
                .orElseThrow(
                        ()->new MetricSnapshotNotFoundException(id)
                );
    }

    @Transactional(readOnly = true)
    public List<MetricSnapshot> findAll(){
        return metricSnapshotRepository.findAll();
    }
}
