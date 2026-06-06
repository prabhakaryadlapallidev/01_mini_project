package com.ashokIt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokIt.DTO.CouncellorDto;
import com.ashokIt.entity.CounsellorEntity;
import com.ashokIt.repo.CounsellorsRepo;


@Service
public class RegistrationService {
	
    @Autowired
	private CounsellorsRepo counsellorsRepo;
	
	
	public String councelloRegister(CouncellorDto councellorDto) {
		Optional <CounsellorEntity> k=counsellorsRepo.findById(councellorDto.getCounsellorId());
		if(k.isPresent())
		{
			return "Counsellor already exist,please login !!!";
		}
		else {
			CounsellorEntity e=new CounsellorEntity();
			e.setEmail(councellorDto.getEmail());
			e.setName(councellorDto.getName());
			e.setCounsellorId(councellorDto.getCounsellorId());
			e.setPwd(councellorDto.getPwd());
			e.setDateCreated(councellorDto.getDateCreated());
			e.setLastUpdatedDate(councellorDto.getLastUpdatedDate());
			
			counsellorsRepo.save(e);
			return "Counsellor registered successfully !!!";
		}
		
	}

	
}
