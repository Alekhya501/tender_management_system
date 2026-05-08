package com.hackathon.services;

import com.hackathon.entity.Tender;
import com.hackathon.repository.TenderRepository;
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
public class TenderServiceTest {

    @Mock
    private TenderRepository tenderRepository;

    @InjectMocks
    private TenderService tenderService;

    @Test
    void testGetAllTenders() {
        when(tenderRepository.findAll()).thenReturn(List.of(new Tender()));
        List<Tender> tenders = tenderService.getAllTenders();
        assertFalse(tenders.isEmpty());
    }

    @Test
    void testGetTenderById() {
        Tender tender = new Tender();
        tender.setId(1L);
        when(tenderRepository.findById(1L)).thenReturn(Optional.of(tender));
        
        Optional<Tender> result = tenderService.getTenderById(1L);
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }
}
