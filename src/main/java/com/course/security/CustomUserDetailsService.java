package com.course.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.course.model.User;
import com.course.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{

	 private final UserRepository userRepository;
	    @Override
	    public UserDetails loadUserByUsername(String username)   {
	        User user = userRepository.findByEmail(username).orElseThrow(() -> new RuntimeException("User Not Found With " + username));

	        return  AuthUser.builder().user(user).build();
	    }
}
