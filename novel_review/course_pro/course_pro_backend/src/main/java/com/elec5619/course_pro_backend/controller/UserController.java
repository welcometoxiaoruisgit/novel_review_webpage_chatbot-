package com.elec5619.course_pro_backend.controller;

import com.elec5619.course_pro_backend.dto.LoginRequest;
import com.elec5619.course_pro_backend.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import com.elec5619.course_pro_backend.model.User;
import com.elec5619.course_pro_backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.elec5619.course_pro_backend.utils.JwtUtil;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@RequestBody User user) {
        try {
            // 调用 UserService 注册用户并获取已注册的用户对象
            User registeredUser = userService.registerUser(user);

            // 创建 ApiResponse 封装响应
            ApiResponse<User> response = new ApiResponse<>(HttpStatus.OK.value(), "Registration successful!", registeredUser);
            return ResponseEntity.ok(response);

        }catch (IllegalArgumentException e) {
            // 捕获邮箱重复的异常
            ApiResponse<User> response = new ApiResponse<>(HttpStatus.CONFLICT.value(), e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        catch (Exception e) {
            // 创建 ApiResponse 错误响应，但泛型类型仍然是 User
            ApiResponse<User> response = new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), "Registration failed!", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 调用 UserService 验证登录
            User user = userService.login(loginRequest.getEmail(), loginRequest.getPwd());

            if (user != null) {
                String token = JwtUtil.generateToken(user.getEmail());
                // 登录成功，返回成功消息
                ApiResponse<String> response = new ApiResponse<>(HttpStatus.OK.value(), "Login successful!", token);
                return ResponseEntity.ok(response);
            } else {
                // 登录失败，返回 401 Unauthorized
                ApiResponse<String> response = new ApiResponse<>(HttpStatus.UNAUTHORIZED.value(), "Invalid username or password!", null);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        } catch (Exception e) {
            // 捕获其他异常，返回 400 Bad Request
            ApiResponse<String> response = new ApiResponse<>(HttpStatus.BAD_REQUEST.value(), "Login failed!", null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }




}
