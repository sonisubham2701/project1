package com.soni.procurement.controller;

import com.soni.procurement.model.Vendor;
import com.soni.procurement.service.VendorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
public class VendorController {

    private static final Logger logger =
            LoggerFactory.getLogger(VendorController.class);

    private final VendorService service;

    public VendorController(VendorService service) {
        this.service = service;
    }

    @PostMapping
    public Vendor createVendor(@RequestBody Vendor vendor) {
        logger.info("Creating vendor: {}", vendor.getName());
        return service.saveVendor(vendor);
    }

    @GetMapping
    public List<Vendor> getVendors() {
        logger.info("Fetching all vendors");
        return service.getAllVendors();
    }
}
