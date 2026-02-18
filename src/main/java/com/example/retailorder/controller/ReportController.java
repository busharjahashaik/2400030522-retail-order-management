package com.example.retailorder.controller;

import com.example.retailorder.dto.SalesReportDto;
import com.example.retailorder.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/sales")
    public SalesReportDto getSalesReport(
            @RequestParam String from,
            @RequestParam String to) {

        LocalDateTime fromDate = LocalDateTime.parse(from);
        LocalDateTime toDate = LocalDateTime.parse(to);

        return reportService.getSalesReport(fromDate, toDate);
    }
}