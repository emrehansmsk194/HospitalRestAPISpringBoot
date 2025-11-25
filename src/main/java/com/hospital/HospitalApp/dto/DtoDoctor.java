package com.hospital.HospitalApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoDoctor {

	private Long id;
	
	private String name;
	
	private String branch;
	
}
