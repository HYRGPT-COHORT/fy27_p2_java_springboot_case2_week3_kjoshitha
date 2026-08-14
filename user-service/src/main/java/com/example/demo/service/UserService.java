package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;

public interface UserService 
{
	UserResponse createUser(UserRequest request);   // Sign Up
	 
    List<UserResponse> getAllUsers();                // GET /api/users
 
    UserResponse getUserById(Integer userId);        // GET /api/users/{userId}
 
    UserResponse login(LoginRequest request);        // POST /api/users/login
 
    User update(Integer id, User user);   
    void delete(Integer id);        

}
