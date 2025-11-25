package com.hospital.HospitalApp.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoPatient {

	private Long id;
	private String name;
	private LocalDate birthDate;
	
	private String gender;
	private String phone;
}
