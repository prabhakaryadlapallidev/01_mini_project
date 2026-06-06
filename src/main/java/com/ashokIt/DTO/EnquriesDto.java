package com.ashokIt.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnquriesDto {

	private Integer enqId;
	private String stuName;
	private String stuPhn;
	private String classMode;
	private Integer courseId;
	private Integer counsellorId;
}
