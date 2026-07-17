package com.enterprise.hms.patient.service.service;

import com.enterprise.hms.patient.service.domain.entity.Patient;
import com.enterprise.hms.patient.service.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {

    private final PatientRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Patient create(Patient entity) {
        log.info("Creating new {}", "Patient");
        Patient saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("patient-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Patient> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
