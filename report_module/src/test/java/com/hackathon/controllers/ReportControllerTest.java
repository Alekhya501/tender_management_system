package com.hackathon.controllers;

import com.hackathon.services.ReportService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ReportControllerTest {
    @Mock private ReportService service;
    @InjectMocks private ReportController controller;

    @Test void testGetTenderAnalytics() {
        when(service.getTenderAnalytics()).thenReturn("{}");
        assertNotNull(controller.getTenderAnalytics());
    }
}
