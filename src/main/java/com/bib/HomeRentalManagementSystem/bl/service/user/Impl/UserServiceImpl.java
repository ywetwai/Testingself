package com.bib.HomeRentalManagementSystem.bl.service.user.Impl;

import com.bib.HomeRentalManagementSystem.bl.service.user.UserService;
import com.bib.HomeRentalManagementSystem.common.enums.Role;
import com.bib.HomeRentalManagementSystem.persistence.dao.user.UserRepository;
import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import com.bib.HomeRentalManagementSystem.web.form.UserForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public void doRegisterNewUser(UserForm userForm) {

        User user = new User(userForm);

        // Encode password
        user.setPassword(passwordEncoder.encode(userForm.getPassword()));

        user.setRole(Role.TENANT);
        user.setCreatedAt(new Date());
        user.setCreatedUser(user.getName());
        user.setDelFlag(false);

        userRepository.save(user);
    }
}
