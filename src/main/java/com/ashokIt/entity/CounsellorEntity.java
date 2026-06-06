package com.ashokIt.entity;

import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Data
@Entity

@Table(name = "counsellors")
public class CounsellorEntity {

	@Id
	private Integer counsellorId;
	@Column(name = "c_name")
	private String name;
	@Column(name = "c_email")
	private String email;
	@Column(name = "c_pwd")
	private String pwd;
	private LocalDateTime dateCreated;
	private LocalDateTime lastUpdatedDate;
	
}
