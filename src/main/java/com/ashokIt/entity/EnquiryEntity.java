package com.ashokIt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name ="enquiries" )
public class EnquiryEntity {

	@Id
	private Integer enqId;
	private String stuName;
	private String stuPhn;
	private String classMode;
	
	@ManyToOne
	@JoinColumn(name = "courseId")
	private CourseEntity course;
	
	@ManyToOne
	@JoinColumn(name = "counsellorId")
	private CounsellorEntity counsellor;
}
