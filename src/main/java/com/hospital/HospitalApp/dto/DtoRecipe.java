package com.hospital.HospitalApp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoRecipe {

	private Long id;
	
	private Long appointmentId;
	
	private String description;
	
	private List<DtoMedicine> medicines;
}
