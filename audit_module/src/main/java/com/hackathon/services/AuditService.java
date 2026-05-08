package com.hackathon.services;

import com.hackathon.entity.Audit;
import com.hackathon.repository.AuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditService {

    private final AuditRepository auditRepository;

    public AuditService(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @Transactional
    public Audit logAuditEvent(String action, Long userId, String details) {
        Audit audit = new Audit(action, userId, LocalDateTime.now(), details);
        return auditRepository.save(audit);
    }

    public List<Audit> getAuditLogs() {
        return auditRepository.findAll();
    }
}
