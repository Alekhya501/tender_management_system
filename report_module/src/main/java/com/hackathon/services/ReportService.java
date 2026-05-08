package com.hackathon.services;

import com.hackathon.entity.Report;
import com.hackathon.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public List<Report> findAll() {
        return reportRepository.findAll();
    }

    public String getTenderAnalytics() {
        // Mock aggregation logic
        return "{\"totalTenders\": 50, \"activeTenders\": 20, \"totalBudget\": 5000000.0}";
    }

    public String getVendorPerformance() {
        // Mock aggregation logic
        return "{\"topVendor\": \"Vendor A\", \"averageRating\": 4.5, \"totalAwards\": 15}";
    }

    public String getSavingsReport() {
        // Mock aggregation logic
        return "{\"totalSavings\": 1200000.0, \"savingsPercentage\": 15.5}";
    }
}
