package com.hackathon.controllers;

import com.hackathon.entity.Vendor;
import com.hackathon.services.VendorService;
import com.hackathon.dtos.VendorInput;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class VendorController {
    private final VendorService service;

    public VendorController(VendorService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Vendor> getAllVendors() {
        return service.findAll();
    }

    @QueryMapping
    public Vendor getVendorById(@Argument Long id) {
        return service.findById(id).orElse(null);
    }

    @MutationMapping
    public Vendor registerVendor(@Argument VendorInput input) {
        Vendor entity = new Vendor();
        entity.setCompanyName(input.companyName());
        entity.setRegistrationNumber(input.registrationNumber());
        entity.setKycStatus("PENDING");
        return service.save(entity);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Vendor approveVendor(@Argument Long id) {
        return service.approveVendor(id);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Vendor rejectVendor(@Argument Long id) {
        return service.rejectVendor(id);
    }

    @MutationMapping
    public Vendor submitQualificationDocuments(@Argument Long id, @Argument String documentUrl) {
        return service.submitQualificationDocuments(id, documentUrl);
    }
}
