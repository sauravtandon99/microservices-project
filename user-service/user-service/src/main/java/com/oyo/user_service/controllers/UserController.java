package com.oyo.user_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oyo.user_service.dto.HotelDto;
import com.oyo.user_service.dto.UserResponse;
import com.oyo.user_service.entity.User;
import com.oyo.user_service.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
    @Autowired
	private UserService userService;
    
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
    	return userService.getUserById(id);
    }
    
    @PostMapping
    public User createUser(@RequestBody User user) {
    	return userService.saveUser(user);
    }
	
}
