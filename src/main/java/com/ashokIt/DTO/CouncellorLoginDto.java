package com.ashokIt.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CouncellorLoginDto {

	private Integer councellorId;
	private String councellorPswd;
}
