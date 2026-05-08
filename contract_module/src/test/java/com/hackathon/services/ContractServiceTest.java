package com.hackathon.services;

import com.hackathon.dtos.ContractInput;
import com.hackathon.entity.Contract;
import com.hackathon.repository.ContractRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ContractServiceTest {

    @Mock
    private ContractRepository repository;

    @InjectMocks
    private ContractService service;

    @Test
    void testAwardContract() {
        Contract contract = new Contract();
        contract.setStatus("GENERATED");
        when(repository.save(any(Contract.class))).thenReturn(contract);
        
        ContractInput input = new ContractInput(1L, 1L, 5000.0);
        Contract result = service.awardContract(input);
        assertNotNull(result);
        assertEquals("GENERATED", result.getStatus());
    }
}
