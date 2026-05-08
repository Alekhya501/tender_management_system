package com.hackathon.services;

import com.hackathon.dtos.ContractInput;
import com.hackathon.entity.Contract;
import com.hackathon.repository.ContractRepository;
import com.hackathon.exceptions.ContractNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContractService {

    private final ContractRepository contractRepository;

    public ContractService(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    public List<Contract> findAll() {
        return contractRepository.findAll();
    }

    public Optional<Contract> findById(Long id) {
        return contractRepository.findById(id);
    }

    public Contract awardContract(ContractInput input) {
        Contract contract = Contract.builder()
                .tenderId(input.tenderId())
                .vendorId(input.vendorId())
                .finalAmount(input.finalAmount())
                .status("GENERATED")
                .build();
        return contractRepository.save(contract);
    }

    public Contract signContract(Long contractId) {
        Contract contract = contractRepository.findById(contractId)
                .orElseThrow(() -> new ContractNotFoundException("Contract not found with id: " + contractId));
        
        contract.setSignedDate(LocalDateTime.now());
        contract.setStatus("SIGNED");
        contract.setDigitalSignature("SIG-" + UUID.randomUUID().toString());
        
        return contractRepository.save(contract);
    }
}
