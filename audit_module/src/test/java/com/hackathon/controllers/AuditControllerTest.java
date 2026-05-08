package com.hackathon.controllers;

import com.hackathon.entity.Audit;
import com.hackathon.services.AuditService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class AuditControllerTest {
    @Mock private AuditService service;
    @InjectMocks private AuditController controller;

    @Test void testGetAuditLogs() {
        when(service.getAuditLogs()).thenReturn(List.of(new Audit()));
        assertNotNull(controller.getAuditLogs());
    }
}
