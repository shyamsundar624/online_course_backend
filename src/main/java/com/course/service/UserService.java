package com.course.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.course.dto.AuthRequest;
import com.course.dto.UserDTO;
import com.course.enums.UserRole;
import com.course.model.User;
import com.course.repository.UserRepository;
import com.course.security.JwtUtils;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private JwtUtils jwtUtils;

	public User register(UserDTO dto) {
		User user = new User();
		user.setUsername(dto.getUsername());

        user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setEmail(dto.getEmail());
		user.setRole(UserRole.valueOf(dto.getRole()));
		return userRepository.save(user);

	}

	public ResponseEntity<?> login(AuthRequest authRequest) {
		Optional<User> optionalUser = userRepository.findByEmail(authRequest.getUsername());

		if (optionalUser.isEmpty()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
		}
		User user = optionalUser.get();
		if (!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
		}
		String token = jwtUtils.generateToken(user.getEmail());
		Map<String, Object> response = new HashMap<>();
		response.put("token", token);
		response.put("username", user.getEmail());
		response.put("role", user.getRole());
		return ResponseEntity.ok(response);

	}
	
	public User getCurrentLoggedInUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		String email = authentication.getName();
		User user = userRepository.findByEmail(email)
				.orElseThrow(()-> new RuntimeException("User Not Found"));
				
		return user;
	}
}
