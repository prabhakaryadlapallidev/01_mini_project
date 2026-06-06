package com.ashokIt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokIt.entity.CourseEntity;

@Repository
public interface CoursesRepo extends JpaRepository<CourseEntity, Integer> {

}
