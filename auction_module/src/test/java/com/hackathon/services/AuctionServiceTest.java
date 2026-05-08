package com.hackathon.services;

import com.hackathon.dtos.AuctionInput;
import com.hackathon.entity.Auction;
import com.hackathon.repository.AuctionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuctionServiceTest {

    @Mock
    private AuctionRepository repository;

    @InjectMocks
    private AuctionService service;

    @Test
    void testStartAuction() {
        Auction auction = new Auction();
        auction.setStatus("STARTED");
        when(repository.save(any(Auction.class))).thenReturn(auction);
        
        AuctionInput input = new AuctionInput(1L, 1000.0, LocalDateTime.now(), LocalDateTime.now().plusHours(1), 10.0);
        Auction result = service.startAuction(input);
        assertNotNull(result);
        assertEquals("STARTED", result.getStatus());
    }
}
