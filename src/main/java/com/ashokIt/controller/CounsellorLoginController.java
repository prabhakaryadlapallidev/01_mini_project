package com.ashokIt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.ashokIt.DTO.CouncellorLoginDto;
import com.ashokIt.service.LoginService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class CounsellorLoginController {

	private LoginService loginService;
	
    @Autowired
	public CounsellorLoginController(LoginService loginService) {
		super();
		this.loginService = loginService;
	}
    
    @GetMapping("/councellor/login")
    public String getMethodName(@RequestBody CouncellorLoginDto councellorLoginDto) {
        return loginService.couLogin(councellorLoginDto);
    }
    
}
