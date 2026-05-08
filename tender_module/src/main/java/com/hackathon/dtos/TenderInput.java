package com.hackathon.dtos;

import java.time.LocalDateTime;

public record TenderInput(String title, String description, Double budget, LocalDateTime deadline) {}
