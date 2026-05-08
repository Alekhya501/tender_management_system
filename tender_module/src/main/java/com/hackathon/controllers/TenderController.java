package com.hackathon.controllers;

import com.hackathon.dtos.TenderInput;
import com.hackathon.entity.Tender;
import com.hackathon.services.TenderService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class TenderController {
    private final TenderService tenderService;

    public TenderController(TenderService tenderService) {
        this.tenderService = tenderService;
    }

    @QueryMapping
    public List<Tender> getAllTenders() {
        return tenderService.getAllTenders();
    }

    @QueryMapping
    public Tender getTenderById(@Argument Long id) {
        return tenderService.getTenderById(id).orElse(null);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tender createTender(@Argument TenderInput input) {
        Tender tender = Tender.builder()
                .title(input.title())
                .description(input.description())
                .budget(input.budget())
                .deadline(input.deadline())
                .status("DRAFT")
                .version(1)
                .build();
        return tenderService.createTender(tender);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tender updateTenderStatus(@Argument Long id, @Argument String status) {
        return tenderService.updateTenderStatus(id, status);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tender extendTenderDeadline(@Argument Long id, @Argument LocalDateTime newDeadline) {
        return tenderService.extendTenderDeadline(id, newDeadline);
    }

    @MutationMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Tender cloneTender(@Argument Long id) {
        return tenderService.cloneTender(id);
    }
}
