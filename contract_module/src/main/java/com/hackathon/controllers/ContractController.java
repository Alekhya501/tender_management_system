package com.hackathon.controllers;

import com.hackathon.dtos.ContractInput;
import com.hackathon.entity.Contract;
import com.hackathon.services.ContractService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    @QueryMapping
    public List<Contract> getAllContracts() {
        return contractService.findAll();
    }

    @QueryMapping
    public Contract getContractById(@Argument Long id) {
        return contractService.findById(id).orElse(null);
    }

    @MutationMapping
    public Contract awardContract(@Argument ContractInput input) {
        return contractService.awardContract(input);
    }

    @MutationMapping
    public Contract signContract(@Argument Long contractId) {
        return contractService.signContract(contractId);
    }
}
