package com.course.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.dto.EnrollmentDTO;
import com.course.model.Enrollment;
import com.course.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

	@Autowired
	private EnrollmentService enrollmentService;

	@PostMapping
	public ResponseEntity<Enrollment> enroll(@RequestBody EnrollmentDTO dto) {
		return ResponseEntity.ok(enrollmentService.enrollStudent(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<Enrollment>> getAllEnroll(){
		return ResponseEntity.ok(enrollmentService.getAllEnroll());
	}
}
