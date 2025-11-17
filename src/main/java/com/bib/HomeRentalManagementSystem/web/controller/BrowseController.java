package com.bib.HomeRentalManagementSystem.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BrowseController {

    @GetMapping("/browse")
    public String showBrowsePage() {
        return "browse_homes";
    }
}
