package com.hackathon.dtos;

public record FraudAlertInput(Long tenderId, String type, String description, String severity, String status) {}
