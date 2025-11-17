package com.bib.HomeRentalManagementSystem.web.controller.owner;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class OwnerContractController {

    @GetMapping("/owner/contract")
    public ModelAndView ownerContract() {

        ModelAndView mav = new ModelAndView("owner/contract");

        Map<String, String> cur = new HashMap<>();
        cur.put("name", "Lease_Agreement_2025.pdf");
        cur.put("start", "01 Jan 2025");
        cur.put("end", "31 Dec 2025");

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
