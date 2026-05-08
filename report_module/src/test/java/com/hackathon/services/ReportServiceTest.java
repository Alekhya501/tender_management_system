package com.hackathon.services;

import com.hackathon.entity.Report;
import com.hackathon.repository.ReportRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

    @Mock
    private ReportRepository repository;

    @InjectMocks
    private ReportService service;

    @Test
    void testGetTenderAnalytics() {
        String analytics = service.getTenderAnalytics();
        assertNotNull(analytics);
        assertTrue(analytics.contains("totalTenders"));
    }
}
