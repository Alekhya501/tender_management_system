package com.hackathon.services;

import com.hackathon.dtos.PaymentInput;
import com.hackathon.entity.Payment;
import com.hackathon.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public Payment createPaymentSchedule(PaymentInput input) {
        Payment payment = new Payment(
                input.contractId(),
                input.amount(),
                input.type(),
                input.scheduleDate(),
                "SCHEDULED"
        );
        return paymentRepository.save(payment);
    }

    @Transactional
    public Payment releasePayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setStatus("RELEASED");
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
}
