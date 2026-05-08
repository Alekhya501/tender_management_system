package com.hackathon.services;

import com.hackathon.entity.Vendor;
import com.hackathon.repository.VendorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class VendorServiceTest {
    @Mock private VendorRepository repository;
    @InjectMocks private VendorService service;

    @Test void testFindAll() {
        when(repository.findAll()).thenReturn(List.of(new Vendor()));
        assertFalse(service.findAll().isEmpty());
    }

    @Test void testSave() {
        Vendor vendor = new Vendor();
        when(repository.save(any(Vendor.class))).thenReturn(vendor);
        assertNotNull(service.save(new Vendor()));
    }
}
