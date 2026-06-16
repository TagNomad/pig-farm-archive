package com.example.pigfarm.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TransferEvent {
    private Long id;
    private Long pigId;
    private String earTag;
    private Long sourcePenId;
    private String sourcePenName;
    private Long targetPenId;
    private String targetPenName;
    private LocalDate transferDate;
    private String reason;
    private String operator;
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPigId() {
        return pigId;
    }

    public void setPigId(Long pigId) {
        this.pigId = pigId;
    }

    public String getEarTag() {
        return earTag;
    }

    public void setEarTag(String earTag) {
        this.earTag = earTag;
    }

    public Long getSourcePenId() {
        return sourcePenId;
    }

    public void setSourcePenId(Long sourcePenId) {
        this.sourcePenId = sourcePenId;
    }

    public String getSourcePenName() {
        return sourcePenName;
    }

    public void setSourcePenName(String sourcePenName) {
        this.sourcePenName = sourcePenName;
    }

    public Long getTargetPenId() {
        return targetPenId;
    }

    public void setTargetPenId(Long targetPenId) {
        this.targetPenId = targetPenId;
    }

    public String getTargetPenName() {
        return targetPenName;
    }

    public void setTargetPenName(String targetPenName) {
        this.targetPenName = targetPenName;
    }

    public LocalDate getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(LocalDate transferDate) {
        this.transferDate = transferDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
