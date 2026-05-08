package com.hackathon.dtos;

import java.time.LocalDateTime;

public record AuctionInput(Long tenderId, Double currentLowestBid, LocalDateTime startTime, LocalDateTime endTime, Double minDecrement) {}
