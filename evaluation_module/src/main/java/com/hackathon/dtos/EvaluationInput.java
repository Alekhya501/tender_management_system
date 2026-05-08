package com.hackathon.dtos;

public record EvaluationInput(Long bidId, Long evaluatorId, Double technicalScore, Double financialScore, String comments) {
}
