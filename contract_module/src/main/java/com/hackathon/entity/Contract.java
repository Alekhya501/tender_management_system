package com.hackathon.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contracts")
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long tenderId;

    @Column(nullable = false)
    private Long vendorId;

    @Column(nullable = false)
    private Double finalAmount;

    private LocalDateTime signedDate;

    @Column(nullable = false)
    private String status;

    private String digitalSignature;

    public Contract() {}

    public Contract(Long id, Long tenderId, Long vendorId, Double finalAmount, LocalDateTime signedDate, String status, String digitalSignature) {
        this.id = id;
        this.tenderId = tenderId;
        this.vendorId = vendorId;
        this.finalAmount = finalAmount;
        this.signedDate = signedDate;
        this.status = status;
        this.digitalSignature = digitalSignature;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTenderId() { return tenderId; }
    public void setTenderId(Long tenderId) { this.tenderId = tenderId; }

    public Long getVendorId() { return vendorId; }
    public void setVendorId(Long vendorId) { this.vendorId = vendorId; }

    public Double getFinalAmount() { return finalAmount; }
    public void setFinalAmount(Double finalAmount) { this.finalAmount = finalAmount; }

    public LocalDateTime getSignedDate() { return signedDate; }
    public void setSignedDate(LocalDateTime signedDate) { this.signedDate = signedDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDigitalSignature() { return digitalSignature; }
    public void setDigitalSignature(String digitalSignature) { this.digitalSignature = digitalSignature; }

    public static ContractBuilder builder() {
        return new ContractBuilder();
    }

    public static class ContractBuilder {
        private Long id;
        private Long tenderId;
        private Long vendorId;
        private Double finalAmount;
        private LocalDateTime signedDate;
        private String status;
        private String digitalSignature;

        public ContractBuilder id(Long id) { this.id = id; return this; }
        public ContractBuilder tenderId(Long tenderId) { this.tenderId = tenderId; return this; }
        public ContractBuilder vendorId(Long vendorId) { this.vendorId = vendorId; return this; }
        public ContractBuilder finalAmount(Double finalAmount) { this.finalAmount = finalAmount; return this; }
        public ContractBuilder signedDate(LocalDateTime signedDate) { this.signedDate = signedDate; return this; }
        public ContractBuilder status(String status) { this.status = status; return this; }
        public ContractBuilder digitalSignature(String digitalSignature) { this.digitalSignature = digitalSignature; return this; }

        public Contract build() {
            return new Contract(id, tenderId, vendorId, finalAmount, signedDate, status, digitalSignature);
        }
    }
}
