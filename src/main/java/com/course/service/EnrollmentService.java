package com.course.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.course.dto.EnrollmentDTO;
import com.course.model.Course;
import com.course.model.Enrollment;
import com.course.model.User;
import com.course.repository.CourseRepository;
import com.course.repository.EnrollmentRepository;
import com.course.repository.UserRepository;

@Service
public class EnrollmentService {
	@Autowired
	private EnrollmentRepository enrollmentRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private UserService userService;

	
	public Enrollment enrollStudent(EnrollmentDTO dto) {
		//User student=userRepository.findById(dto.getStudentId()).orElseThrow();
		User student=userService.getCurrentLoggedInUser();
		Course course=courseRepository.findById(dto.getCourseId()).orElseThrow();
		Enrollment enrollment=new Enrollment();
		enrollment.setCourse(course);
		enrollment.setStudent(student);
		enrollment.setEnrollmentDate(LocalDate.now());
		return enrollmentRepository.save(enrollment);
	}
	
	public List<Enrollment> getAllEnroll(){
		User student=userService.getCurrentLoggedInUser();
	return	enrollmentRepository.findByStudentId(student.getId());
	}
}
