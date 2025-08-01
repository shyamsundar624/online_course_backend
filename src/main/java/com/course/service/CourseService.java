package com.course.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.course.dto.CourseDTO;
import com.course.model.Course;
import com.course.model.User;
import com.course.repository.CourseRepository;
import com.course.repository.UserRepository;

@Service
public class CourseService {

	@Autowired
	private CourseRepository courseRepository;
	@Autowired
	private UserRepository userRepository;

	public Course createCourse(CourseDTO dto) {
	//User instructor = userRepository.findById(dto.getInstructorId()).orElseThrow();	
	Course course=new Course();
	course.setTitle(dto.getTitle());
	course.setDescription(dto.getDescription());
//	course.setInstructor(instructor);
	return courseRepository.save(course);
	
	}
	
	public List<Course> getAllCourses(){
		return courseRepository.findAll();
	}
}
