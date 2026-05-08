package com.hackathon.controllers;

import com.hackathon.entity.FraudAlert;
import com.hackathon.services.FraudAlertService;
import com.hackathon.services.FraudService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class FraudAlertControllerTest {
    @Mock private FraudAlertService service;
    @InjectMocks private FraudAlertController controller;

    @Test void testGetAllFraudAlerts() {
        when(service.findAll()).thenReturn(List.of(new FraudAlert()));
        assertNotNull(controller.getAllFraudAlerts());
    }
}
