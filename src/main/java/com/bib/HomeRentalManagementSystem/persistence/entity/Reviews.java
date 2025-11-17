package com.bib.HomeRentalManagementSystem.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Reviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long property_id;
    private Long tenant_id;
    private String comment;
    private int rating;
    private Date created_at;
    private Date updated_at;
    private String created_user;
    private String updated_user;
    private boolean delFlag;
}
