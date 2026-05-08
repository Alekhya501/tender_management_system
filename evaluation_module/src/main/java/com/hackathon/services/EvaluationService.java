package com.hackathon.services;

import com.hackathon.entity.Evaluation;
import com.hackathon.repository.EvaluationRepository;
import com.hackathon.exceptions.EvaluationNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluationService {
    private final EvaluationRepository repository;

    public EvaluationService(EvaluationRepository repository) {
        this.repository = repository;
    }

    public List<Evaluation> findAll() {
        return repository.findAll();
    }

    public Evaluation findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EvaluationNotFoundException("Evaluation not found with id: " + id));
    }

    public Evaluation evaluateBid(Long bidId, Long evaluatorId, Double technicalScore, Double financialScore, String comments) {
        if (technicalScore < 0 || technicalScore > 100) {
            throw new IllegalArgumentException("Technical score must be between 0 and 100");
        }
        if (financialScore < 0 || financialScore > 100) {
            throw new IllegalArgumentException("Financial score must be between 0 and 100");
        }

        Double finalScore = (technicalScore * 0.7) + (financialScore * 0.3);

        Evaluation evaluation = new Evaluation();
        evaluation.setBidId(bidId);
        evaluation.setEvaluatorId(evaluatorId);
        evaluation.setTechnicalScore(technicalScore);
        evaluation.setFinancialScore(financialScore);
        evaluation.setFinalScore(finalScore);
        evaluation.setComments(comments);

        return repository.save(evaluation);
    }
}
