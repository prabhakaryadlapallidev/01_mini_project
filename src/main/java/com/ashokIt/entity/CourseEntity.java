package com.ashokIt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "courses")
public class CourseEntity {

	@Id
	private Integer courseId;
	private String courseName;
}
