package com.hospital.HospitalApp.dto;

import java.time.LocalDate;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoPatientIU {
	
	@NotEmpty(message = "İsim alanı boş bırakılamaz!")
	@Size(min = 3, max = 35, message = "İsim alanı en az 3, en fazla 35 karakterden oluşabilir!")
	private String name;
	private LocalDate birthDate;
	
	@NotEmpty(message = "Cinsiyet alanı boş bırakılamaz!")
	private String gender;
	
	@Pattern(regexp = "^$|^[0-9]{10}$", message = "Telefon numarası 10 haneli olmalıdır.")
	private String phone;

}
