package com.elec5619.course_pro_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer UserId;

    @Column(name = "Username")
    private String username;

    @Column(name = "pwd")
    private String pwd;

    @Column(name = "email")
    private String email;

}