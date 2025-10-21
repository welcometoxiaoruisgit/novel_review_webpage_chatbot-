package com.elec5619.course_pro_backend.service.impl;

import com.elec5619.course_pro_backend.model.User;
import com.elec5619.course_pro_backend.repository.UserRepository;
import com.elec5619.course_pro_backend.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        System.out.println(users);
        return users;
    }

    @Override
    public User registerUser(User user){
        if (userRepository.existsByEmail(user.getEmail())) {
            // 可以根据需要抛出异常，或者返回相应的错误消息
            throw new IllegalArgumentException("Email already exists!");
        }
        return userRepository.save(user);
    }

    @Override
    public User login(String email, String pwd) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent() && user.get().getPwd().equals(pwd)) {
            return user.get();  // 用户名和密码匹配，返回用户对象
        } else {
            return null;  // 用户名或密码错误
        }
    }
}
