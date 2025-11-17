package com.bib.HomeRentalManagementSystem.web.controller.tenant;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/tenant")
public class TenantController {
    @GetMapping("/dashboard")
    public ModelAndView tenantDashboard() {
        ModelAndView mv = new ModelAndView("tenant/tenantDashboard");
        mv.addObject("page", "dashboard");
        mv.addObject("pageTitle", "Dashboard");
        return mv;
    }

    @GetMapping("/availableProperties")
    public ModelAndView tenantAvailableProperties() {
        ModelAndView mv = new ModelAndView("tenant/availableProperties");
        mv.addObject("page", "availableProperties");
        mv.addObject("pageTitle", "Available Properties");
        return mv;
    }

    @GetMapping("/myRentals")
    public ModelAndView myRentals() {
        ModelAndView mv = new ModelAndView("tenant/myRentals");
        mv.addObject("page", "myRentals");
        mv.addObject("pageTitle", "My Rentals");
        return mv;
    }

    @GetMapping("/payments")
    public ModelAndView payments() {
        ModelAndView mv = new ModelAndView("tenant/payments");
        mv.addObject("page", "payments");
        mv.addObject("pageTitle", "Payments");
        return mv;
    }

    @GetMapping("/maintenance")
    public ModelAndView maintenance() {
        ModelAndView mv = new ModelAndView("tenant/maintenance");
        mv.addObject("page", "maintenance");
        mv.addObject("pageTitle", "Maintenance");
        return mv;
    }

    @GetMapping("/documents")
    public ModelAndView documents() {
        ModelAndView mv = new ModelAndView("tenant/documents");
        mv.addObject("page", "documents");
        mv.addObject("pageTitle", "Documents");
        return mv;
    }

    @GetMapping("/contract")
    public ModelAndView contract() {
        ModelAndView mv = new ModelAndView("tenant/contract");
        mv.addObject("page", "contract");
        mv.addObject("pageTitle", "Contract");
        return mv;
    }

    @GetMapping("/profile")
    public ModelAndView profile() {
        ModelAndView mv = new ModelAndView("tenant/profile");
        mv.addObject("page", "profile");
        mv.addObject("pageTitle", "Profile");
        return mv;
    }
}