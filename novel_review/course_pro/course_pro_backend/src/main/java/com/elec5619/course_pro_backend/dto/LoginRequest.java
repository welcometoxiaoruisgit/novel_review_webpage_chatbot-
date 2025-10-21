package com.elec5619.course_pro_backend.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String pwd;
}
