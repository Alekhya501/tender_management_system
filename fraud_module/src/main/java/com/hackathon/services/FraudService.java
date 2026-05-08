package com.hackathon.services;

import com.hackathon.entity.FraudAlert;
import com.hackathon.repository.FraudAlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FraudService {

    private final FraudAlertRepository fraudAlertRepository;

    public FraudService(FraudAlertRepository fraudAlertRepository) {
        this.fraudAlertRepository = fraudAlertRepository;
    }

    @Transactional
    public boolean detectBidCollusion(Long tenderId) {
        // Mock logic: randomly flag collusion for demonstration
        if (tenderId % 2 == 0) {
            flagViolation(tenderId, "COLLUSION", "Detected suspicious bidding patterns suggesting collusion", "HIGH");
            return true;
        }
        return false;
    }

    @Transactional
    public FraudAlert flagViolation(Long tenderId, String type, String description, String severity) {
        FraudAlert alert = new FraudAlert(tenderId, type, description, severity, "OPEN");
        return fraudAlertRepository.save(alert);
    }

    public List<FraudAlert> getFraudAlerts() {
        return fraudAlertRepository.findAll();
    }
}
