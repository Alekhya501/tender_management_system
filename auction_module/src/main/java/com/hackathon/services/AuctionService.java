package com.hackathon.services;

import com.hackathon.dtos.AuctionInput;
import com.hackathon.entity.Auction;
import com.hackathon.repository.AuctionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AuctionService {

    private final AuctionRepository auctionRepository;

    public AuctionService(AuctionRepository auctionRepository) {
        this.auctionRepository = auctionRepository;
    }

    public List<Auction> findAll() {
        return auctionRepository.findAll();
    }

    public Optional<Auction> findById(Long id) {
        return auctionRepository.findById(id);
    }

    public Auction createAuction(AuctionInput input) {
        Auction auction = new Auction();
        auction.setTenderId(input.tenderId());
        auction.setStartTime(input.startTime());
        auction.setEndTime(input.endTime());
        auction.setMinDecrement(input.minDecrement());
        auction.setStatus("CREATED");
        auction.setCurrentLowestBid(input.currentLowestBid());
        return auctionRepository.save(auction);
    }

    @Transactional
    public Auction startAuction(AuctionInput input) {
        // For simplicity, we use createAuction as startAuction if it doesn't exist
        Auction auction = createAuction(input);
        auction.setStatus("STARTED");
        return auctionRepository.save(auction);
    }

    @Transactional
    public Auction placeBidInAuction(Long auctionId, Long bidderId, Double bidAmount) {
        Auction auction = findById(auctionId).orElseThrow(() -> new RuntimeException("Auction not found"));

        if (!"STARTED".equals(auction.getStatus())) {
            throw new RuntimeException("Auction is not started");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(auction.getStartTime()) || now.isAfter(auction.getEndTime())) {
            throw new RuntimeException("Auction is not active");
        }

        if (auction.getCurrentLowestBid() != null && auction.getCurrentLowestBid() != Double.MAX_VALUE) {
            if (bidAmount > (auction.getCurrentLowestBid() - auction.getMinDecrement())) {
                throw new RuntimeException("Bid must be lower than current lowest bid by at least " + auction.getMinDecrement());
            }
        }

        auction.setCurrentLowestBid(bidAmount);
        auction.setLastBidderId(bidderId);

        // Auto-extend: If a bid is placed in the last 2 minutes, extend endTime by 5 minutes
        if (now.isAfter(auction.getEndTime().minusMinutes(2))) {
            auction.setEndTime(auction.getEndTime().plusMinutes(5));
        }

        return auctionRepository.save(auction);
    }
}
