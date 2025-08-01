package com.course.dto;

import com.course.enums.UserRole;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserDTO {
	private String username;
    private  String password;
    private String email;
    private String role;
}
