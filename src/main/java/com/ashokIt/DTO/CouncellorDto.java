package com.ashokIt.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouncellorDto {

	private Integer counsellorId;
	private String name;
	private String email;
	private String pwd;
	private LocalDateTime dateCreated;
	private LocalDateTime lastUpdatedDate;
	
}
