package com.hackathon.controllers;

import com.hackathon.dtos.AuctionInput;
import com.hackathon.entity.Auction;
import com.hackathon.services.AuctionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
class AuctionControllerTest {
    @Mock private AuctionService service;
    @InjectMocks private AuctionController controller;

    @Test void testStartAuction() {
        AuctionInput input = new AuctionInput(1L, 1000.0, LocalDateTime.now(), LocalDateTime.now().plusHours(1), 10.0);
        when(service.startAuction(any(AuctionInput.class))).thenReturn(new Auction());
        assertNotNull(controller.startAuction(input));
    }
}
