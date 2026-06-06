package com.ashokIt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokIt.DTO.CouncellorLoginDto;
import com.ashokIt.entity.CounsellorEntity;
import com.ashokIt.repo.CounsellorsRepo;

@Service
public class LoginService {

	@Autowired
	private CounsellorsRepo counsellorsRepo;

	public String couLogin(CouncellorLoginDto councellorLoginDto) {
		Optional <CounsellorEntity> k=counsellorsRepo.findByCounsellorIdAndPwd(councellorLoginDto.getCouncellorId(),councellorLoginDto.getCouncellorPswd());
		if(k.isEmpty())
		{
			return "Invalid credentails,Login with valid credentails";
		}
		else{
			return "User logged-in successfully!!!";
		}
	}
}
