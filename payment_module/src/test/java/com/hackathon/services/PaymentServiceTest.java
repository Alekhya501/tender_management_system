package com.hackathon.services;

import com.hackathon.entity.Payment;
import com.hackathon.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PaymentServiceTest {

    @Mock
    private PaymentRepository repository;

    @InjectMocks
    private PaymentService service;

    @Test
    void testReleasePayment() {
        Payment payment = new Payment();
        payment.setStatus("RELEASED");
        when(repository.findById(1L)).thenReturn(Optional.of(payment));
        when(repository.save(any(Payment.class))).thenReturn(payment);
        
        Payment result = service.releasePayment(1L);
        assertNotNull(result);
        assertEquals("RELEASED", result.getStatus());
    }
}
