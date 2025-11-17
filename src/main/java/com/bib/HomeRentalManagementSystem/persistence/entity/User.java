package com.bib.HomeRentalManagementSystem.persistence.entity;

import com.bib.HomeRentalManagementSystem.common.enums.Role;
import com.bib.HomeRentalManagementSystem.web.form.UserForm;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Data
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String userImage;
    private Date createdAt;
    private Date updatedAt;
    private String createdUser;
    private String updatedUser;
    private boolean delFlag;

    @Transient
    MultipartFile file;

    public User(UserForm userForm) {
        this.id = userForm.getId();
        this.name = userForm.getName();
        this.email = userForm.getEmail();
        this.password = userForm.getPassword();
        this.phone = userForm.getPhone();
        this.role = userForm.getRole();
        this.userImage = userForm.getUserImage();
        this.file = userForm.getFile();
    }
}