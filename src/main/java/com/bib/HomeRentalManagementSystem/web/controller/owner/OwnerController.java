package com.bib.HomeRentalManagementSystem.web.controller.owner;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OwnerController {

    @GetMapping("/owner")
    public String showOwnerDashboard() {

        return "owner/ownerdashboard";
    }
}
