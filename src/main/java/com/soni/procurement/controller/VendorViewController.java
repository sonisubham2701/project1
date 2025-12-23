package com.soni.procurement.controller;

import com.soni.procurement.model.Vendor;
import com.soni.procurement.service.VendorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/vendors")
public class VendorViewController {

    private final VendorService service;

    public VendorViewController(VendorService service) {
        this.service = service;
    }

    // LIST PAGE
    @GetMapping
    public String showVendors(Model model) {
        model.addAttribute("vendors", service.getAllVendors());
        model.addAttribute("vendor", new Vendor());
        return "vendors";
    }

    // SAVE / UPDATE
    @PostMapping("/save")
    public String saveVendor(
            @Valid @ModelAttribute Vendor vendor,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("vendors", service.getAllVendors());
            return "vendors";
        }

        service.saveVendor(vendor);
        return "redirect:/vendors";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String editVendor(@PathVariable Long id, Model model) {
        model.addAttribute("vendor", service.getVendorById(id));
        model.addAttribute("vendors", service.getAllVendors());
        return "vendors";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteVendor(@PathVariable Long id) {
        service.deleteVendor(id);
        return "redirect:/vendors";
    }
}



