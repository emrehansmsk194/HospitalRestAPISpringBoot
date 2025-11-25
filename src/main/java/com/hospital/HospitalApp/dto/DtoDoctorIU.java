package com.hospital.HospitalApp.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoDoctorIU {

	@NotEmpty(message = "İsim alanı boş bırakılamaz!")
	@Size(min = 3, max = 35, message = "İsim alanı en az 3, en fazla 35 karakterden oluşabilir!")
	private String name;
	
	@NotEmpty(message = "Branş alanı boş bırakılamaz!")
	@Size(max = 50, message = "Branş alanı en fazla 50 karakterden oluşabilir!")
	private String branch;
}
