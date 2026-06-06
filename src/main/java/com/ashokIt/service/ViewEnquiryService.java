
package com.ashokIt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokIt.entity.EnquiryEntity;
import com.ashokIt.repo.EnquriesRepo;

@Service
public class ViewEnquiryService {
	@Autowired
	private EnquriesRepo enquriesRepo;
	public List<EnquiryEntity> getEnquiryData(Integer councellorId) {
		
		return enquriesRepo.findByCounsellor_CounsellorId(councellorId);
	}

}
