package com.example.pigfarm.controller;

import com.example.pigfarm.auth.RequireRole;
import com.example.pigfarm.common.ApiResponse;
import com.example.pigfarm.dto.DashboardStats;
import com.example.pigfarm.dto.OutboundCostReport;
import com.example.pigfarm.mapper.ReportMapper;
import com.example.pigfarm.service.ReportService;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportMapper reportMapper;
    private final ReportService reportService;

    public ReportController(ReportMapper reportMapper, ReportService reportService) {
        this.reportMapper = reportMapper;
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public ApiResponse<DashboardStats> dashboard() {
        return ApiResponse.ok(reportMapper.dashboardStats());
    }

    @GetMapping("/outbound-cost")
    @RequireRole({"ADMIN", "FARM_MANAGER"})
    public ApiResponse<OutboundCostReport> outboundCost(@RequestParam(required = false) String batchNo,
                                                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ApiResponse.ok(reportService.outboundCost(batchNo, startDate, endDate));
    }
}
