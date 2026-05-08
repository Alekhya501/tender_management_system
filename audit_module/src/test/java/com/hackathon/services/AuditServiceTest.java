package com.hackathon.services;

import com.hackathon.entity.Audit;
import com.hackathon.repository.AuditRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuditServiceTest {

    @Mock
    private AuditRepository repository;

    @InjectMocks
    private AuditService service;

    @Test
    void testLogAuditEvent() {
        Audit audit = new Audit();
        when(repository.save(any(Audit.class))).thenReturn(audit);
        
        assertNotNull(service.logAuditEvent("TEST", 1L, "Details"));
    }
}
