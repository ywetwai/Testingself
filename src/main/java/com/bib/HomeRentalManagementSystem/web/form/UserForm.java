package com.bib.HomeRentalManagementSystem.web.form;

import com.bib.HomeRentalManagementSystem.common.enums.Role;
import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserForm {

    private long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private Role role;
    private String userImage;
    MultipartFile file;

    public UserForm(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.phone = user.getPhone();
        this.role = user.getRole();
        this.userImage = user.getUserImage();
        this.file = user.getFile();
    }
}