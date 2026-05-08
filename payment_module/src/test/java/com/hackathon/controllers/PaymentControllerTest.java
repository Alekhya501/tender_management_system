package com.hackathon.controllers;

import com.hackathon.dtos.PaymentInput;
import com.hackathon.entity.Payment;
import com.hackathon.services.PaymentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
class PaymentControllerTest {
    @Mock private PaymentService service;
    @InjectMocks private PaymentController controller;

    @Test void testCreatePaymentSchedule() {
        PaymentInput input = new PaymentInput(1L, 1000.0, "MILESTONE", LocalDateTime.now());
        when(service.createPaymentSchedule(any(PaymentInput.class))).thenReturn(new Payment());
        assertNotNull(controller.createPaymentSchedule(input));
    }
}
