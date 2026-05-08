package com.hackathon.controllers;

import com.hackathon.entity.Audit;
import com.hackathon.services.AuditService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @QueryMapping
    public List<Audit> getAuditLogs() {
        return auditService.getAuditLogs();
    }
}
