package com.hackathon.controllers;

import com.hackathon.dtos.VendorInput;
import com.hackathon.entity.Vendor;
import com.hackathon.services.VendorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class VendorControllerTest {
    @Mock private VendorService service;
    @InjectMocks private VendorController controller;

    @Test void testGetVendorById() {
        when(service.findById(1L)).thenReturn(Optional.of(new Vendor()));
        assertNotNull(controller.getVendorById(1L));
    }

    @Test void testCreateVendor() {
        VendorInput input = new VendorInput("Test Co", "REG123");
        when(service.save(any(Vendor.class))).thenReturn(new Vendor());
        assertNotNull(controller.registerVendor(input));
    }
}
