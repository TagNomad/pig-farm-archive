package com.example.pigfarm.dto;

import java.math.BigDecimal;
import java.util.List;

public class OutboundCostReport {
    private List<OutboundCostRow> rows;
    private long outboundCount;
    private BigDecimal totalWeight;
    private BigDecimal totalIncome;
    private BigDecimal totalCost;
    private BigDecimal estimatedProfit;

    public List<OutboundCostRow> getRows() {
        return rows;
    }

    public void setRows(List<OutboundCostRow> rows) {
        this.rows = rows;
    }

    public long getOutboundCount() {
        return outboundCount;
    }

    public void setOutboundCount(long outboundCount) {
        this.outboundCount = outboundCount;
    }

    public BigDecimal getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(BigDecimal totalWeight) {
        this.totalWeight = totalWeight;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public BigDecimal getEstimatedProfit() {
        return estimatedProfit;
    }

    public void setEstimatedProfit(BigDecimal estimatedProfit) {
        this.estimatedProfit = estimatedProfit;
    }
}
