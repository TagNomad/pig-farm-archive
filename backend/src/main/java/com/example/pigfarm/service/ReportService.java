package com.example.pigfarm.service;

import com.example.pigfarm.dto.OutboundCostReport;
import com.example.pigfarm.dto.OutboundCostRow;
import com.example.pigfarm.mapper.ReportMapper;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
    private final ReportMapper reportMapper;

    public ReportService(ReportMapper reportMapper) {
        this.reportMapper = reportMapper;
    }

    public OutboundCostReport outboundCost(String batchNo, LocalDate startDate, LocalDate endDate) {
        List<OutboundCostRow> rows = reportMapper.outboundCost(batchNo, startDate, endDate);
        OutboundCostReport report = new OutboundCostReport();
        report.setRows(rows);
        report.setOutboundCount(rows.stream().mapToLong(OutboundCostRow::getOutboundCount).sum());
        report.setTotalWeight(sum(rows, "weight"));
        report.setTotalIncome(sum(rows, "income"));
        report.setTotalCost(sum(rows, "cost"));
        report.setEstimatedProfit(sum(rows, "profit"));
        return report;
    }

    private BigDecimal sum(List<OutboundCostRow> rows, String field) {
        return rows.stream().map(row -> switch (field) {
            case "weight" -> row.getTotalWeight();
            case "income" -> row.getTotalIncome();
            case "cost" -> row.getTotalCost();
            case "profit" -> row.getEstimatedProfit();
            default -> BigDecimal.ZERO;
        }).reduce(BigDecimal.ZERO, (left, right) -> left.add(right == null ? BigDecimal.ZERO : right));
    }
}
