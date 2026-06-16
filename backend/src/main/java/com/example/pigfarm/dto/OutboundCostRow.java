package com.example.pigfarm.dto;

import java.math.BigDecimal;

public class OutboundCostRow {
    private String batchNo;
    private long outboundCount;
    private BigDecimal totalWeight;
    private BigDecimal totalIncome;
    private BigDecimal vaccineCost;
    private BigDecimal otherCost;
    private BigDecimal totalCost;
    private BigDecimal estimatedProfit;

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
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

    public BigDecimal getVaccineCost() {
        return vaccineCost;
    }

    public void setVaccineCost(BigDecimal vaccineCost) {
        this.vaccineCost = vaccineCost;
    }

    public BigDecimal getOtherCost() {
        return otherCost;
    }

    public void setOtherCost(BigDecimal otherCost) {
        this.otherCost = otherCost;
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
