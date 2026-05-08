package com.hackathon.services;

import com.hackathon.entity.FraudAlert;
import com.hackathon.repository.FraudAlertRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FraudServiceTest {

    @Mock
    private FraudAlertRepository repository;

    @InjectMocks
    private FraudService service;

    @Test
    void testDetectBidCollusion() {
        // Tender ID 2 should return true based on mock logic (2 % 2 == 0)
        when(repository.save(any(FraudAlert.class))).thenReturn(new FraudAlert());
        boolean result = service.detectBidCollusion(2L);
        assertTrue(result);
    }
}
