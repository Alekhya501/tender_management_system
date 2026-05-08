package com.hackathon.dtos;

import java.time.LocalDateTime;

public record PaymentInput(Long contractId, Double amount, String type, LocalDateTime scheduleDate) {
}
