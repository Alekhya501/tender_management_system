package com.hackathon.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Auction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long tenderId;
    private Double currentLowestBid;
    private Long lastBidderId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
    private Double minDecrement;

    public Auction() {
    }

    public Auction(Long id, Long tenderId, Double currentLowestBid, Long lastBidderId, LocalDateTime startTime, LocalDateTime endTime, String status, Double minDecrement) {
        this.id = id;
        this.tenderId = tenderId;
        this.currentLowestBid = currentLowestBid;
        this.lastBidderId = lastBidderId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.minDecrement = minDecrement;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTenderId() {
        return tenderId;
    }

    public void setTenderId(Long tenderId) {
        this.tenderId = tenderId;
    }

    public Double getCurrentLowestBid() {
        return currentLowestBid;
    }

    public void setCurrentLowestBid(Double currentLowestBid) {
        this.currentLowestBid = currentLowestBid;
    }

    public Long getLastBidderId() {
        return lastBidderId;
    }

    public void setLastBidderId(Long lastBidderId) {
        this.lastBidderId = lastBidderId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getMinDecrement() {
        return minDecrement;
    }

    public void setMinDecrement(Double minDecrement) {
        this.minDecrement = minDecrement;
    }
}
