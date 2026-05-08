package com.hackathon.controllers;

import com.hackathon.dtos.BidInput;
import com.hackathon.entity.Bid;
import com.hackathon.services.BidService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BidControllerTest {
    @Mock private BidService service;
    @InjectMocks private BidController controller;

    @Test void testGetBidById() {
        Bid mockBid = new Bid();
        when(service.findById(anyLong())).thenReturn(mockBid);
        assertNotNull(controller.getBidById(1L));
    }

    @Test void testSubmitBid() {
        BidInput input = new BidInput(1L, 1L, 1000.0);
        Bid mockBid = new Bid();
        mockBid.setId(1L);
        when(service.createBid(anyLong(), anyLong(), anyDouble())).thenReturn(mockBid);
        when(service.submitBid(anyLong())).thenReturn(new Bid());
        assertNotNull(controller.submitBid(input));
    }
}
