package com.bib.HomeRentalManagementSystem.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";
    }

//    @GetMapping("/login")
//    public ModelAndView login() {
//        ModelAndView mv = new ModelAndView("auths/login");
//        return mv;
//    }
//
//    @GetMapping("/signup")
//    public ModelAndView signup() {
//        ModelAndView mv = new ModelAndView("signup");
//        return mv;
//    }

    @GetMapping("/forgotPassword")
    public ModelAndView forgotpassword() {
        ModelAndView mv = new ModelAndView("forgotPassword");
        return mv;
    }

    @GetMapping("/resetPassword")
    public ModelAndView resetpassword() {
        ModelAndView mv = new ModelAndView("resetPassword");
        return mv;
    }
}