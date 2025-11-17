package com.bib.HomeRentalManagementSystem.bl.service.user;

import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import com.bib.HomeRentalManagementSystem.web.form.UserForm;

import java.util.Optional;

public interface UserService {

    Optional<User> getUserByEmail(String email);

    void doRegisterNewUser(UserForm userForm);
}