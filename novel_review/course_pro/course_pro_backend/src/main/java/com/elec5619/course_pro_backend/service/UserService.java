package com.elec5619.course_pro_backend.service;

import com.elec5619.course_pro_backend.model.User;

import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    List<User> getAllUsers();

    User registerUser(User user);

    User login(String email, String password);

}

