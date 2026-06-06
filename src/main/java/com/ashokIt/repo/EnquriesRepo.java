package com.ashokIt.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokIt.entity.EnquiryEntity;

@Repository
public interface EnquriesRepo extends JpaRepository<EnquiryEntity, Integer> {
	public List<EnquiryEntity> findByCounsellor_CounsellorId(Integer counsellorId);

}
