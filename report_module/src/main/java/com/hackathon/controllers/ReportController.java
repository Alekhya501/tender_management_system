package com.hackathon.controllers;

import com.hackathon.entity.Report;
import com.hackathon.services.ReportService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @QueryMapping
    public List<Report> getAllReports() {
        return reportService.findAll();
    }

    @QueryMapping
    public String getTenderAnalytics() {
        return reportService.getTenderAnalytics();
    }

    @QueryMapping
    public String getVendorPerformance() {
        return reportService.getVendorPerformance();
    }

    @QueryMapping
    public String getSavingsReport() {
        return reportService.getSavingsReport();
    }
}
