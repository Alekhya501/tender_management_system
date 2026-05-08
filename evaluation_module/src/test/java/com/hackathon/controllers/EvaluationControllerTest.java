package com.hackathon.controllers;

import com.hackathon.dtos.EvaluationInput;
import com.hackathon.entity.Evaluation;
import com.hackathon.services.EvaluationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EvaluationControllerTest {
    @Mock private EvaluationService service;
    @InjectMocks private EvaluationController controller;

    @Test void testEvaluateBid() {
        EvaluationInput input = new EvaluationInput(1L, 1L, 80.0, 90.0, "Comments");
        when(service.evaluateBid(1L, 1L, 80.0, 90.0, "Comments")).thenReturn(new Evaluation());
        assertNotNull(controller.evaluateBid(input));
    }
}
