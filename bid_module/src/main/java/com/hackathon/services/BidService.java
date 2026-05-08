package com.hackathon.services;

import com.hackathon.entity.Bid;
import com.hackathon.entity.BidState;
import com.hackathon.repository.BidRepository;
import com.hackathon.exceptions.BidNotFoundException;
import com.hackathon.security.EncryptionUtility;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BidService {
    private final BidRepository repository;

    public BidService(BidRepository repository) {
        this.repository = repository;
    }

    public List<Bid> findAll() {
        return repository.findAll();
    }

    public List<Bid> getBidsByTender(Long tenderId) {
        return repository.findAll().stream()
                .filter(bid -> bid.getTenderId().equals(tenderId))
                .toList();
    }

    public Bid findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BidNotFoundException("Bid not found with id: " + id));
    }

    public Bid createBid(Long tenderId, Long vendorId, Double amount) {
        validateTenderDeadline(tenderId);

        Bid bid = new Bid();
        bid.setTenderId(tenderId);
        bid.setVendorId(vendorId);
        bid.setAmount(amount);
        bid.setStatus("CREATED");
        bid.setSubmissionTime(LocalDateTime.now());
        
        return repository.save(bid);
    }

    public Bid submitBid(Long bidId) {
        Bid bid = findById(bidId);
        
        if (!"CREATED".equals(bid.getStatus())) {
            throw new IllegalStateException("Only CREATED bids can be submitted");
        }

        validateTenderDeadline(bid.getTenderId());

        try {
            String encrypted = EncryptionUtility.encrypt(bid.getAmount().toString());
            bid.setEncryptedAmount(encrypted);
            bid.setStatus("SUBMITTED");
            bid.setSubmissionTime(LocalDateTime.now());
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed", e);
        }

        return repository.save(bid);
    }

    public Bid updateBid(Long id, Double amount) {
        Bid bid = findById(id);
        if (!"CREATED".equals(bid.getStatus())) {
            throw new IllegalStateException("Bid cannot be modified after submission");
        }
        validateTenderDeadline(bid.getTenderId());
        bid.setAmount(amount);
        return repository.save(bid);
    }

    public boolean withdrawBid(Long id) {
        Bid bid = findById(id);
        if ("LOCKED".equals(bid.getStatus()) || "OPENED".equals(bid.getStatus())) {
            throw new IllegalStateException("Bid is locked and cannot be withdrawn");
        }
        repository.delete(bid);
        return true;
    }

    private void validateTenderDeadline(Long tenderId) {
        // Mock validation
    }

    public Bid save(Bid bid) {
        return repository.save(bid);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new BidNotFoundException("Bid not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
