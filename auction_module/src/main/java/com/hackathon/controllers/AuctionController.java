package com.hackathon.controllers;

import com.hackathon.dtos.AuctionInput;
import com.hackathon.entity.Auction;
import com.hackathon.services.AuctionService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @QueryMapping
    public List<Auction> getAllAuctions() {
        return auctionService.findAll();
    }

    @QueryMapping
    public Auction getAuctionById(@Argument Long id) {
        return auctionService.findById(id).orElse(null);
    }

    @MutationMapping
    public Auction startAuction(@Argument AuctionInput input) {
        return auctionService.startAuction(input);
    }

    @MutationMapping
    public Auction placeBidInAuction(@Argument Long auctionId, @Argument Long bidderId, @Argument Double bidAmount) {
        return auctionService.placeBidInAuction(auctionId, bidderId, bidAmount);
    }
}
