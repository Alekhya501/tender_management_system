package com.hackathon.services;

import com.hackathon.entity.Evaluation;
import com.hackathon.repository.EvaluationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EvaluationServiceTest {

    @Mock
    private EvaluationRepository repository;

    @InjectMocks
    private EvaluationService service;

    @Test
    void testEvaluateBid() {
        Evaluation evaluation = new Evaluation();
        evaluation.setFinalScore(83.0);
        when(repository.save(any(Evaluation.class))).thenReturn(evaluation);
        
        Evaluation result = service.evaluateBid(1L, 1L, 80.0, 90.0, "Good");
        assertNotNull(result);
        assertEquals(83.0, result.getFinalScore());
    }
}
