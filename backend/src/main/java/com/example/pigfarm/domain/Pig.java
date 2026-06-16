package com.example.pigfarm.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pig {
    private Long id;
    private String earTag;
    private String gender;
    private LocalDate birthDate;
    private String breed;
    private String fatherLine;
    private String motherLine;
    private Long batchId;
    private String batchNo;
    private Long currentPenId;
    private String currentPenName;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEarTag() {
        return earTag;
    }

    public void setEarTag(String earTag) {
        this.earTag = earTag;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getFatherLine() {
        return fatherLine;
    }

    public void setFatherLine(String fatherLine) {
        this.fatherLine = fatherLine;
    }

    public String getMotherLine() {
        return motherLine;
    }

    public void setMotherLine(String motherLine) {
        this.motherLine = motherLine;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getCurrentPenId() {
        return currentPenId;
    }

    public void setCurrentPenId(Long currentPenId) {
        this.currentPenId = currentPenId;
    }

    public String getCurrentPenName() {
        return currentPenName;
    }

    public void setCurrentPenName(String currentPenName) {
        this.currentPenName = currentPenName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
