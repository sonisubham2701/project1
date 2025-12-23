package com.soni.procurement.service;

import com.soni.procurement.model.Vendor;
import com.soni.procurement.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository repository;

    public VendorService(VendorRepository repository) {
        this.repository = repository;
    }

    public Vendor saveVendor(Vendor vendor) {
        return repository.save(vendor);
    }

    public List<Vendor> getAllVendors() {
        return repository.findAll();
    }
    public Vendor getVendorById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteVendor(Long id) {
        repository.deleteById(id);
    }

}
