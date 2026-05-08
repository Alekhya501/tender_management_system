package com.hackathon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bidId;
    private Long evaluatorId;
    private Double technicalScore;
    private Double financialScore;
    private Double finalScore;
    private String comments;

    public Evaluation() {
    }

    public Evaluation(Long id, Long bidId, Long evaluatorId, Double technicalScore, Double financialScore, Double finalScore, String comments) {
        this.id = id;
        this.bidId = bidId;
        this.evaluatorId = evaluatorId;
        this.technicalScore = technicalScore;
        this.financialScore = financialScore;
        this.finalScore = finalScore;
        this.comments = comments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBidId() {
        return bidId;
    }

    public void setBidId(Long bidId) {
        this.bidId = bidId;
    }

    public Long getEvaluatorId() {
        return evaluatorId;
    }

    public void setEvaluatorId(Long evaluatorId) {
        this.evaluatorId = evaluatorId;
    }

    public Double getTechnicalScore() {
        return technicalScore;
    }

    public void setTechnicalScore(Double technicalScore) {
        this.technicalScore = technicalScore;
    }

    public Double getFinancialScore() {
        return financialScore;
    }

    public void setFinancialScore(Double financialScore) {
        this.financialScore = financialScore;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public static EvaluationBuilder builder() {
        return new EvaluationBuilder();
    }

    public static class EvaluationBuilder {
        private Long id;
        private Long bidId;
        private Long evaluatorId;
        private Double technicalScore;
        private Double financialScore;
        private Double finalScore;
        private String comments;

        public EvaluationBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public EvaluationBuilder bidId(Long bidId) {
            this.bidId = bidId;
            return this;
        }

        public EvaluationBuilder evaluatorId(Long evaluatorId) {
            this.evaluatorId = evaluatorId;
            return this;
        }

        public EvaluationBuilder technicalScore(Double technicalScore) {
            this.technicalScore = technicalScore;
            return this;
        }

        public EvaluationBuilder financialScore(Double financialScore) {
            this.financialScore = financialScore;
            return this;
        }

        public EvaluationBuilder finalScore(Double finalScore) {
            this.finalScore = finalScore;
            return this;
        }

        public EvaluationBuilder comments(String comments) {
            this.comments = comments;
            return this;
        }

        public Evaluation build() {
            return new Evaluation(id, bidId, evaluatorId, technicalScore, financialScore, finalScore, comments);
        }
    }
}
