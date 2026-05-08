package com.hackathon.controllers;

import com.hackathon.entity.FraudAlert;
import com.hackathon.services.FraudAlertService;
import com.hackathon.dtos.FraudAlertInput;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class FraudAlertController {
    private final FraudAlertService service;

    public FraudAlertController(FraudAlertService service) {
        this.service = service;
    }

    @QueryMapping
    public List<FraudAlert> getAllFraudAlerts() {
        return service.findAll();
    }

    @QueryMapping
    public FraudAlert getFraudAlertById(@Argument Long id) {
        return service.findById(id).orElse(null);
    }

    @MutationMapping
    public FraudAlert createFraudAlert(@Argument FraudAlertInput input) {
        FraudAlert entity = new FraudAlert();
        entity.setTenderId(input.tenderId());
        entity.setType(input.type());
        entity.setDescription(input.description());
        entity.setSeverity(input.severity());
        entity.setStatus(input.status());
        return service.save(entity);
    }
}
