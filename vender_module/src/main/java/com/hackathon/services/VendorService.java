package com.hackathon.services;

import com.hackathon.entity.Vendor;
import com.hackathon.repository.VendorRepository;
import com.hackathon.exceptions.VendorNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendorService {
    private final VendorRepository repository;

    public VendorService(VendorRepository repository) {
        this.repository = repository;
    }

    public List<Vendor> findAll() {
        return repository.findAll();
    }

    public Optional<Vendor> findById(Long id) {
        return repository.findById(id);
    }

    public Vendor save(Vendor entity) {
        return repository.save(entity);
    }
    
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new VendorNotFoundException("Vendor not found with id: " + id);
        }
        repository.deleteById(id);
    }

    public Vendor submitQualificationDocuments(Long id, String documentUrl) {
        Vendor vendor = repository.findById(id)
                .orElseThrow(() -> new VendorNotFoundException("Vendor not found with id: " + id));
        vendor.setDocumentUrl(documentUrl);
        vendor.setKycStatus("PENDING");
        return repository.save(vendor);
    }

    public Vendor approveVendor(Long id) {
        Vendor vendor = repository.findById(id)
                .orElseThrow(() -> new VendorNotFoundException("Vendor not found with id: " + id));
        vendor.setKycStatus("APPROVED");
        return repository.save(vendor);
    }

    public Vendor rejectVendor(Long id) {
        Vendor vendor = repository.findById(id)
                .orElseThrow(() -> new VendorNotFoundException("Vendor not found with id: " + id));
        vendor.setKycStatus("REJECTED");
        return repository.save(vendor);
    }
}
