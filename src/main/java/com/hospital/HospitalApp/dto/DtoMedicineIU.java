package com.hospital.HospitalApp.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoMedicineIU {

	@NotEmpty(message = "İlaç adı boş bırakılamaz!")
	private String name;
	
	@NotEmpty(message = "Doz bilgisi boş bırakılamaz!")
	private String dosage;
	
}
