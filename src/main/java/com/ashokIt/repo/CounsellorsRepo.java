package com.ashokIt.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokIt.entity.CounsellorEntity;

@Repository
public interface CounsellorsRepo extends JpaRepository<CounsellorEntity, Integer> {
 Optional<CounsellorEntity> findByCounsellorIdAndPwd(Integer Id,String password);
}
