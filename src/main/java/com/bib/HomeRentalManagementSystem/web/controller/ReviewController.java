package com.bib.HomeRentalManagementSystem.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @GetMapping("/all")
    public String showAllReviews(Model model) {

        return "review/review_standalone";
    }

    @PostMapping("/submit")
    public String submitReview(
            @RequestParam Long propertyId,
            @RequestParam Long tenantId,
            @RequestParam String comment,
            @RequestParam Integer rating
    ) {

        return "redirect:/property/" + propertyId;
    }

    @PostMapping("/booking/create")
    public String createBooking(
            @RequestParam Long propertyId,
            @RequestParam Long tenantId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate
    ) {

        return "redirect:/property/" + propertyId;
    }
}