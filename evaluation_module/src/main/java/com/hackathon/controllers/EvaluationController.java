package com.hackathon.controllers;

import com.hackathon.dtos.EvaluationInput;
import com.hackathon.entity.Evaluation;
import com.hackathon.services.EvaluationService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EvaluationController {
    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @QueryMapping
    public List<Evaluation> getAllEvaluations() {
        return evaluationService.findAll();
    }

    @QueryMapping
    public Evaluation getEvaluationById(@Argument Long id) {
        return evaluationService.findById(id);
    }

    @MutationMapping
    public Evaluation createEvaluation(@Argument EvaluationInput input) {
        return evaluateBid(input);
    }

    @MutationMapping
    public Evaluation evaluateBid(@Argument EvaluationInput input) {
        return evaluationService.evaluateBid(
                input.bidId(),
                input.evaluatorId(),
                input.technicalScore(),
                input.financialScore(),
                input.comments()
        );
    }
}
