package com.hackathon.controllers;

import com.hackathon.dtos.PaymentInput;
import com.hackathon.entity.Payment;
import com.hackathon.services.PaymentService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @MutationMapping
    public Payment createPaymentSchedule(@Argument PaymentInput input) {
        return paymentService.createPaymentSchedule(input);
    }

    @MutationMapping
    public Payment releasePayment(@Argument Long paymentId) {
        return paymentService.releasePayment(paymentId);
    }

    @QueryMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }
}
