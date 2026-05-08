package com.hackathon.services;

import com.hackathon.entity.Bid;
import com.hackathon.repository.BidRepository;
import com.hackathon.exceptions.BidNotFoundException;
import com.hackathon.security.EncryptionUtility;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BidServiceTest {

    @Mock
    private BidRepository repository;

    @InjectMocks
    private BidService service;

    @Test
    void testFindAll() {
        when(repository.findAll()).thenReturn(List.of(new Bid()));
        assertFalse(service.findAll().isEmpty());
    }

    @Test
    void testCreateBid() {
        Bid bid = new Bid();
        when(repository.save(any(Bid.class))).thenReturn(bid);
        
        assertNotNull(service.createBid(1L, 1L, 100.0));
    }
}
