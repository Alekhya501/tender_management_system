package com.hackathon.controllers;

import com.hackathon.entity.FraudAlert;
import com.hackathon.services.FraudService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class FraudController {

    private final FraudService fraudService;

    public FraudController(FraudService fraudService) {
        this.fraudService = fraudService;
    }

    @QueryMapping
    public List<FraudAlert> getFraudAlerts() {
        return fraudService.getFraudAlerts();
    }

    @MutationMapping
    public Boolean detectBidCollusion(@Argument Long tenderId) {
        return fraudService.detectBidCollusion(tenderId);
    }
}
