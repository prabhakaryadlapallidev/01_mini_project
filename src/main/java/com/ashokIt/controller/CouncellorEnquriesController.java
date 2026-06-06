package com.ashokIt.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ashokIt.DTO.CourseDto;
import com.ashokIt.DTO.EnquriesDto;
import com.ashokIt.entity.EnquiryEntity;
import com.ashokIt.service.AddEnquiryService;
import com.ashokIt.service.CourseService;
import com.ashokIt.service.ViewEnquiryService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;





@RestController
public class CouncellorEnquriesController {

	@Autowired
	private CourseService courseService;
	
	@Autowired
	private AddEnquiryService addEnquiryService;
	
	@Autowired
	private ViewEnquiryService viewEnquiryService;
	
	
	@PostMapping("/add/course")
	public String addCourse(@RequestBody CourseDto courseDto )
	{
		return courseService.addCourse(courseDto);
		
	}
	
	@PostMapping("/add/enquiry")
	public String addEnquiry(@RequestBody EnquriesDto enquriesDto) {
		
		
		return addEnquiryService.addEnquiry(enquriesDto);
	}
	
	
	@GetMapping("/enquirydata/{councellorId}")
	public List<EnquiryEntity> getMethodName(@PathVariable Integer councellorId) {
		return viewEnquiryService.getEnquiryData(councellorId);
	}
	
	
}
