package com.hackathon.services;

import com.hackathon.entity.Tender;
import com.hackathon.exceptions.ResourceNotFoundException;
import com.hackathon.repository.TenderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TenderService {
    private final TenderRepository tenderRepository;

    public TenderService(TenderRepository tenderRepository) {
        this.tenderRepository = tenderRepository;
    }

    public List<Tender> getAllTenders() {
        return tenderRepository.findAll();
    }

    public Optional<Tender> getTenderById(Long id) {
        return tenderRepository.findById(id);
    }

    public Tender createTender(Tender tender) {
        if (tender.getStatus() == null) {
            tender.setStatus("DRAFT");
        }
        if (tender.getVersion() == null) {
            tender.setVersion(1);
        }
        return tenderRepository.save(tender);
    }

    public Tender updateTenderStatus(Long id, String status) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found with id: " + id));
        tender.setStatus(status.toUpperCase());
        tender.setVersion(tender.getVersion() + 1);
        return tenderRepository.save(tender);
    }

    public Tender extendTenderDeadline(Long id, LocalDateTime newDeadline) {
        Tender tender = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found with id: " + id));
        tender.setDeadline(newDeadline);
        tender.setVersion(tender.getVersion() + 1);
        return tenderRepository.save(tender);
    }

    public Tender cloneTender(Long id) {
        Tender original = tenderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tender not found with id: " + id));
        Tender clone = new Tender();
        clone.setTitle(original.getTitle() + " (Clone)");
        clone.setDescription(original.getDescription());
        clone.setBudget(original.getBudget());
        clone.setDeadline(original.getDeadline());
        clone.setStatus("DRAFT");
        clone.setVersion(1);
        return tenderRepository.save(clone);
    }
}
