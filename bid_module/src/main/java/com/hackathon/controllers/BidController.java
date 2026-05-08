package com.hackathon.controllers;

import com.hackathon.dtos.BidInput;
import com.hackathon.entity.Bid;
import com.hackathon.services.BidService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BidController {
    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }

    @QueryMapping
    public List<Bid> getAllBids() {
        return bidService.findAll();
    }

    @QueryMapping
    public Bid getBidById(@Argument Long id) {
        return bidService.findById(id);
    }

    @QueryMapping
    public List<Bid> getBidsByTender(@Argument Long tenderId) {
        return bidService.getBidsByTender(tenderId);
    }

    @MutationMapping
    public Bid submitBid(@Argument BidInput input) {
        Bid bid = bidService.createBid(input.tenderId(), input.vendorId(), input.amount());
        return bidService.submitBid(bid.getId());
    }

    @MutationMapping
    public Bid updateBid(@Argument Long id, @Argument Double amount) {
        return bidService.updateBid(id, amount);
    }

    @MutationMapping
    public Boolean withdrawBid(@Argument Long id) {
        return bidService.withdrawBid(id);
    }
}
