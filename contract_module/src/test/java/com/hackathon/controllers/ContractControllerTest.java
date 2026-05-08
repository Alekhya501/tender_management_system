package com.hackathon.controllers;

import com.hackathon.dtos.ContractInput;
import com.hackathon.entity.Contract;
import com.hackathon.services.ContractService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ContractControllerTest {
    @Mock private ContractService service;
    @InjectMocks private ContractController controller;

    @Test void testAwardContract() {
        ContractInput input = new ContractInput(1L, 1L, 5000.0);
        when(service.awardContract(any(ContractInput.class))).thenReturn(new Contract());
        assertNotNull(controller.awardContract(input));
    }
}
