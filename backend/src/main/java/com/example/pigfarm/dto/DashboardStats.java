package com.example.pigfarm.dto;

import java.math.BigDecimal;

public class DashboardStats {
    private long activePigs;
    private long outboundPigs;
    private long penCount;
    private long batchCount;
    private BigDecimal monthIncome;
    private BigDecimal monthProfit;

    public long getActivePigs() {
        return activePigs;
    }

    public void setActivePigs(long activePigs) {
        this.activePigs = activePigs;
    }

    public long getOutboundPigs() {
        return outboundPigs;
    }

    public void setOutboundPigs(long outboundPigs) {
        this.outboundPigs = outboundPigs;
    }

    public long getPenCount() {
        return penCount;
    }

    public void setPenCount(long penCount) {
        this.penCount = penCount;
    }

    public long getBatchCount() {
        return batchCount;
    }

    public void setBatchCount(long batchCount) {
        this.batchCount = batchCount;
    }

    public BigDecimal getMonthIncome() {
        return monthIncome;
    }

    public void setMonthIncome(BigDecimal monthIncome) {
        this.monthIncome = monthIncome;
    }

    public BigDecimal getMonthProfit() {
        return monthProfit;
    }

    public void setMonthProfit(BigDecimal monthProfit) {
        this.monthProfit = monthProfit;
    }
}
