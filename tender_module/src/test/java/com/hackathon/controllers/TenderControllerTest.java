package com.hackathon.controllers;

import com.hackathon.entity.Tender;
import com.hackathon.services.TenderService;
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
public class TenderControllerTest {

    @Mock
    private TenderService tenderService;

    @InjectMocks
    private TenderController tenderController;

    @Test
    void testGetAllTenders() {
        when(tenderService.getAllTenders()).thenReturn(List.of(new Tender()));
        List<Tender> result = tenderController.getAllTenders();
        assertFalse(result.isEmpty());
    }

    @Test
    void testGetTenderById() {
        Tender tender = new Tender();
        tender.setId(1L);
        when(tenderService.getTenderById(1L)).thenReturn(Optional.of(tender));
        
        Tender result = tenderController.getTenderById(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }
}
