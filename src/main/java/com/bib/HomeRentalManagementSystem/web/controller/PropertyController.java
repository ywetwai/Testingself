package com.bib.HomeRentalManagementSystem.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PropertyController {

    @GetMapping("/property/{id}")
    public String showPropertyDetail(@PathVariable Long id) {

        return "property/property_detail";
    }
}
