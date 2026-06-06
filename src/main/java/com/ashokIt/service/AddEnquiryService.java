package com.ashokIt.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokIt.DTO.EnquriesDto;
import com.ashokIt.entity.EnquiryEntity;
import com.ashokIt.repo.CounsellorsRepo;
import com.ashokIt.repo.CoursesRepo;
import com.ashokIt.repo.EnquriesRepo;


@Service
public class AddEnquiryService {
	
	@Autowired
	private CounsellorsRepo counsellorsRepo;
	
	@Autowired
	private CoursesRepo coursesRepo;

	@Autowired
	private EnquriesRepo enquriesRepo;

	public String addEnquiry(EnquriesDto enquriesDto) {
		Optional <EnquiryEntity> e=enquriesRepo.findById(enquriesDto.getEnqId());
		
		if(e.isPresent())
		{
			return "Enquiry is already present in sytsem ";
		}
		else {
			
			EnquiryEntity en=new EnquiryEntity();
			
			en.setEnqId(enquriesDto.getEnqId());
			
			en.setStuName(enquriesDto.getStuName());
			
			en.setStuPhn(enquriesDto.getStuPhn());
			
			en.setClassMode(enquriesDto.getClassMode());
			
			en.setCourse(coursesRepo.findById(enquriesDto.getCourseId()).orElseThrow(()-> new RuntimeException("Counsellor not found")));
			
			en.setCounsellor(counsellorsRepo.findById(enquriesDto.getCounsellorId()).orElseThrow(() ->
            new RuntimeException("Counsellor not found")));
			
			enquriesRepo.save(en);
			
			return "enquiry added successfully..!!!";
		}
		
	}
	
	

}
