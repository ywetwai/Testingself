package com.bib.HomeRentalManagementSystem.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @GetMapping("/{bookingId}/confirm")
    public String showConfirmBookingPage(@PathVariable Long bookingId, Model model) {
        // 1. Mock Property Object
        Map<String, Object> mockProperty = new HashMap<>();
        mockProperty.put("id", 1L);
        mockProperty.put("title", "Modern 2BR Apartment");
        mockProperty.put("price", 350);

        // 2. Mock Booking Object (UNPAID အနေဖြင့် စမ်းသပ်ရန်)
        Map<String, Object> mockBooking = new HashMap<>();
        mockBooking.put("id", bookingId);
        mockBooking.put("startDate", "2025-11-01");
        mockBooking.put("endDate", "2025-11-30");
        mockBooking.put("paymentStatus", "UNPAID"); // CONFIRMED/PENDING Dynamic
        mockBooking.put("serviceFee", 10);
        mockBooking.put("property", mockProperty); // Property Object

        model.addAttribute("booking", mockBooking);

        return "booking/confirm_booking";
    }

    @PostMapping("/confirm")
    public String confirmBooking(
            @RequestParam Long bookingId,
            @RequestParam String paymentStatus,
            @RequestParam Long propertyId
    ) {

        return "redirect:/booking/" + bookingId + "/confirm";
    }

    @PostMapping("/create")
    public String createBooking(
            @RequestParam Long propertyId,
            @RequestParam Long tenantId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate
    ) {

        Long newBookingId = 1L;

        return "redirect:/booking/" + newBookingId + "/confirm";
    }
}