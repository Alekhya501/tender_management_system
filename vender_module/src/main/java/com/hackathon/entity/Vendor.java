package com.hackathon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String companyName;
    private String registrationNumber;
    private String kycStatus;
    private String documentUrl;

    public Vendor() {
    }

    public Vendor(Long id, String companyName, String registrationNumber, String kycStatus, String documentUrl) {
        this.id = id;
        this.companyName = companyName;
        this.registrationNumber = registrationNumber;
        this.kycStatus = kycStatus;
        this.documentUrl = documentUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(String kycStatus) {
        this.kycStatus = kycStatus;
    }

    public String getDocumentUrl() {
        return documentUrl;
    }

    public void setDocumentUrl(String documentUrl) {
        this.documentUrl = documentUrl;
    }

    public static VendorBuilder builder() {
        return new VendorBuilder();
    }

    public static class VendorBuilder {
        private Long id;
        private String companyName;
        private String registrationNumber;
        private String kycStatus;
        private String documentUrl;

        public VendorBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public VendorBuilder companyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        public VendorBuilder registrationNumber(String registrationNumber) {
            this.registrationNumber = registrationNumber;
            return this;
        }

        public VendorBuilder kycStatus(String kycStatus) {
            this.kycStatus = kycStatus;
            return this;
        }

        public VendorBuilder documentUrl(String documentUrl) {
            this.documentUrl = documentUrl;
            return this;
        }

        public Vendor build() {
            return new Vendor(id, companyName, registrationNumber, kycStatus, documentUrl);
        }
    }
}
