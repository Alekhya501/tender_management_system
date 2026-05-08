package com.hackathon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Bid {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long tenderId;
    private Long vendorId;
    private Double amount;
    private String encryptedAmount;
    private LocalDateTime submissionTime;
    private String status;

    public Bid() {
    }

    public Bid(Long id, Long tenderId, Long vendorId, Double amount, String encryptedAmount, LocalDateTime submissionTime, String status) {
        this.id = id;
        this.tenderId = tenderId;
        this.vendorId = vendorId;
        this.amount = amount;
        this.encryptedAmount = encryptedAmount;
        this.submissionTime = submissionTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTenderId() {
        return tenderId;
    }

    public void setTenderId(Long tenderId) {
        this.tenderId = tenderId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getEncryptedAmount() {
        return encryptedAmount;
    }

    public void setEncryptedAmount(String encryptedAmount) {
        this.encryptedAmount = encryptedAmount;
    }

    public LocalDateTime getSubmissionTime() {
        return submissionTime;
    }

    public void setSubmissionTime(LocalDateTime submissionTime) {
        this.submissionTime = submissionTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static class Builder {
        private Long id;
        private Long tenderId;
        private Long vendorId;
        private Double amount;
        private String encryptedAmount;
        private LocalDateTime submissionTime;
        private String status;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder tenderId(Long tenderId) {
            this.tenderId = tenderId;
            return this;
        }

        public Builder vendorId(Long vendorId) {
            this.vendorId = vendorId;
            return this;
        }

        public Builder amount(Double amount) {
            this.amount = amount;
            return this;
        }

        public Builder encryptedAmount(String encryptedAmount) {
            this.encryptedAmount = encryptedAmount;
            return this;
        }

        public Builder submissionTime(LocalDateTime submissionTime) {
            this.submissionTime = submissionTime;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Bid build() {
            return new Bid(id, tenderId, vendorId, amount, encryptedAmount, submissionTime, status);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
