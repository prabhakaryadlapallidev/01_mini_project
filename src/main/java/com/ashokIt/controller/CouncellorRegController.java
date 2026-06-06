package com.ashokIt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ashokIt.DTO.CouncellorDto;
import com.ashokIt.service.RegistrationService;

@RestController
public class CouncellorRegController {

	
	private RegistrationService registrationService;
	
	@Autowired
	public CouncellorRegController(RegistrationService registrationService) {
		super();
		this.registrationService = registrationService;
	}
	
	
	@PostMapping("/councellor/registeration")
	public String councellorRegistration(@RequestBody CouncellorDto councellorDto)
	{
		System.out.println(councellorDto.getEmail());
		System.out.println(councellorDto.getName());
		System.out.println(councellorDto.getClass());
		return registrationService.councelloRegister(councellorDto);
		
	}


	
	
}
