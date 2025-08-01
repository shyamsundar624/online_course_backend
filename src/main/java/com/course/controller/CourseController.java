package com.course.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.dto.CourseDTO;
import com.course.model.Course;
import com.course.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;
	
	@PostMapping
	public ResponseEntity<Course> create(@RequestBody CourseDTO dto){
		return ResponseEntity.ok(courseService.createCourse(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<Course>> getAll(){
		return ResponseEntity.ok(courseService.getAllCourses());
	}
}
