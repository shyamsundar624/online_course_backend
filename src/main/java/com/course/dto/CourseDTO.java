package com.course.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CourseDTO {
	private String title;
	private String description;
	private Long instructorId;
}
