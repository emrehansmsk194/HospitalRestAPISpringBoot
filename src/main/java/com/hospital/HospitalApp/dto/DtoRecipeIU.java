package com.hospital.HospitalApp.dto;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoRecipeIU {

	@NotNull(message = "appointment_id boş bırakılamaz!")
	private Long appointmentId;
	
	@NotNull(message = "Açıklama kısmı boş bırakılamaz!")
	private String description;
	@NotNull(message = "İlaç listesi boş bırakılamaz")
	private List<DtoMedicineIU> medicines;
}
