package com.hackathon.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tenders")
public class Tender {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private Double budget;

    @Column(nullable = false)
    private LocalDateTime deadline;

    @Column(nullable = false)
    private Integer version;

    @Column(nullable = false)
    private String status;

    public Tender() {}

    public Tender(Long id, String title, String description, Double budget, LocalDateTime deadline, Integer version, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.deadline = deadline;
        this.version = version;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getBudget() { return budget; }
    public void setBudget(Double budget) { this.budget = budget; }

    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public TenderState getTenderState() {
        return switch (status) {
            case "DRAFT" -> new Draft();
            case "PUBLISHED" -> new Published();
            case "OPEN" -> new Open();
            case "CLOSED" -> new Closed();
            case "EVALUATION" -> new Evaluation();
            case "AWARDED" -> new Awarded();
            case "CANCELLED" -> new Cancelled();
            default -> throw new IllegalStateException("Unexpected value: " + status);
        };
    }

    public void setTenderState(TenderState state) {
        this.status = state.getState();
    }

    public static TenderBuilder builder() {
        return new TenderBuilder();
    }

    public static class TenderBuilder {
        private Long id;
        private String title;
        private String description;
        private Double budget;
        private LocalDateTime deadline;
        private Integer version;
        private String status;

        public TenderBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public TenderBuilder title(String title) {
            this.title = title;
            return this;
        }

        public TenderBuilder description(String description) {
            this.description = description;
            return this;
        }

        public TenderBuilder budget(Double budget) {
            this.budget = budget;
            return this;
        }

        public TenderBuilder deadline(LocalDateTime deadline) {
            this.deadline = deadline;
            return this;
        }

        public TenderBuilder version(Integer version) {
            this.version = version;
            return this;
        }

        public TenderBuilder status(String status) {
            this.status = status;
            return this;
        }

        public Tender build() {
            return new Tender(id, title, description, budget, deadline, version, status);
        }
    }
}
