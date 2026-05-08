package com.hackathon.services;

import com.hackathon.entity.FraudAlert;
import com.hackathon.repository.FraudAlertRepository;
import com.hackathon.exceptions.FraudAlertNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FraudAlertService {
    private final FraudAlertRepository repository;

    public FraudAlertService(FraudAlertRepository repository) {
        this.repository = repository;
    }

    public List<FraudAlert> findAll() {
        return repository.findAll();
    }

    public Optional<FraudAlert> findById(Long id) {
        return Optional.ofNullable(repository.findById(id)
            .orElseThrow(() -> new FraudAlertNotFoundException("FraudAlert not found with id: " + id)));
    }

    public FraudAlert save(FraudAlert entity) {
        return repository.save(entity);
    }
    
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new FraudAlertNotFoundException("FraudAlert not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
