package com.enterprise.hms.patient.service.service;

import com.enterprise.hms.patient.service.domain.entity.Insurance;
import com.enterprise.hms.patient.service.repository.InsuranceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsuranceService {

    private final InsuranceRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Insurance create(Insurance entity) {
        log.info("Creating new {}", "Insurance");
        Insurance saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("insurance-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Insurance> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
