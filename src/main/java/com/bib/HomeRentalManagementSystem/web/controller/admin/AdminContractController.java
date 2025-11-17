package com.bib.HomeRentalManagementSystem.web.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminContractController {

    @GetMapping("/contract")
    public ModelAndView adminContract() {

        ModelAndView mav = new ModelAndView("admin/contract");

        // Current
        Map<String, String> cur = new HashMap<>();
        cur.put("name", "Lease_Agreement_2025.pdf");
        cur.put("start", "01 Jan 2025");
        cur.put("end", "31 Dec 2025");

        // History
        List<Map<String, String>> history = new ArrayList<>();

        history.add(Map.of(
                "name", "Lease_Agreement_2024.pdf",
                "start", "01 Jan 2024",
                "end", "31 Dec 2024"
        ));

        history.add(Map.of(
                "name", "Lease_Agreement_2023.pdf",
                "start", "01 Jan 2023",
                "end", "31 Dec 2023"
        ));

        mav.addObject("currentContract", cur);
        mav.addObject("history", history);
        return mav;
    }
}