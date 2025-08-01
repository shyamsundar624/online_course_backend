package com.course.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.dto.AuthRequest;
import com.course.dto.UserDTO;
import com.course.model.User;
import com.course.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
@Autowired
private UserService userService;

@PostMapping("/register")
public ResponseEntity<User> register(@RequestBody UserDTO dto){
	return ResponseEntity.ok(userService.register(dto));
}

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody AuthRequest req){
    return userService.login(req);
}
}
