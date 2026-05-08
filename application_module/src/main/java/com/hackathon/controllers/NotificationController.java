package com.hackathon.controllers;

import com.hackathon.entity.Bid;
import com.hackathon.entity.Contract;
import com.hackathon.entity.Evaluation;
import com.hackathon.entity.Tender;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

@Controller
public class NotificationController {

    @SubscriptionMapping
    public Flux<Tender> tenderPublished() {
        return Flux.empty();
    }

    @SubscriptionMapping
    public Flux<Bid> bidSubmitted() {
        return Flux.empty();
    }

    @SubscriptionMapping
    public Flux<Evaluation> evaluationCompleted() {
        return Flux.empty();
    }

    @SubscriptionMapping
    public Flux<Contract> contractAwarded() {
        return Flux.empty();
    }
}
