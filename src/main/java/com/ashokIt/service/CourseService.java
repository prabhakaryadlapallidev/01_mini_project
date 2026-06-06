package com.ashokIt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokIt.DTO.CourseDto;
import com.ashokIt.entity.CourseEntity;
import com.ashokIt.repo.CoursesRepo;

@Service
public class CourseService {
	
	@Autowired
	private CoursesRepo coursesRepo;

	public String addCourse(CourseDto courseDto) {
		Optional <CourseEntity> c=coursesRepo.findById(courseDto.getCourseId());
		if(c.isPresent())
		{
			return "course is already present!!!";
		}
		else {
			CourseEntity e=new CourseEntity();
			e.setCourseId(courseDto.getCourseId());
			e.setCourseName(courseDto.getCourseName());
			coursesRepo.save(e);
			return "course added successfully";
		}
		
	}

}
