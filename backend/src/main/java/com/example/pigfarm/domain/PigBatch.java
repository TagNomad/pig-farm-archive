package com.example.pigfarm.domain;

import java.time.LocalDate;

public class PigBatch {
    private Long id;
    private String batchNo;
    private LocalDate entryDate;
    private String breed;
    private String source;
    private Long initialPenId;
    private String initialPenName;
    private String remark;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Long getInitialPenId() {
        return initialPenId;
    }

    public void setInitialPenId(Long initialPenId) {
        this.initialPenId = initialPenId;
    }

    public String getInitialPenName() {
        return initialPenName;
    }

    public void setInitialPenName(String initialPenName) {
        this.initialPenName = initialPenName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
