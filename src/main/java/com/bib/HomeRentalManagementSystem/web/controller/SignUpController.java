package com.bib.HomeRentalManagementSystem.web.controller;

import com.bib.HomeRentalManagementSystem.bl.service.user.UserService;
import com.bib.HomeRentalManagementSystem.common.util.FileUploadUtil;
import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import com.bib.HomeRentalManagementSystem.web.form.UserForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

@Controller
public class SignUpController {

    @Autowired
    private UserService userService;

    @GetMapping("/signup")
    public ModelAndView signup() {
        ModelAndView mv = new ModelAndView("signup");
        mv.addObject("userForm", new UserForm());
        return mv;
    }

    @PostMapping("/submit")
    public ModelAndView registerNewUser(
            @ModelAttribute("userForm") UserForm userForm,
            @RequestParam("confirmPassword") String confirmPassword) throws IOException {

        ModelAndView mv = new ModelAndView("signup");

        // Password match check
        if (!userForm.getPassword().equals(confirmPassword)) {
            mv.addObject("error", "Passwords do not match!");
            return mv;
        }

        // Phone validation
        if (!userForm.getPhone().matches("^09[0-9]{7,9}$")) {
            mv.addObject("error", "Invalid phone number! Must start with 09 and contain 9–11 digits.");
            return mv;
        }

        // Email exists check (fixed!)
        if (userService.getUserByEmail(userForm.getEmail()).isPresent()) {
            mv.addObject("error", "User with this email already exists!");
            return mv;
        }

        // Image upload
        if (userForm.getFile() != null && !userForm.getFile().isEmpty()) {
            String fileName = StringUtils.cleanPath(
                    Objects.requireNonNull(userForm.getFile().getOriginalFilename())
            );
            FileUploadUtil.saveFile(fileName, userForm.getFile());
            userForm.setUserImage(fileName);
        }

        try {
            // Save user
            userService.doRegisterNewUser(userForm);

            return new ModelAndView("redirect:/profile?email=" + userForm.getEmail());

        } catch (Exception e) {
            mv.addObject("error", e.getMessage());
            return mv;
        }
    }

    @GetMapping("/profile")
    public ModelAndView profile(@RequestParam("email") String email) {
        Optional<User> optionalUser = userService.getUserByEmail(email);

        ModelAndView mv = new ModelAndView("profileTesting");

        mv.addObject("user", optionalUser.orElse(null));

        return mv;
    }
}
