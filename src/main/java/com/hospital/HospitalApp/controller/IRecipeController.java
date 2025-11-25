package com.hospital.HospitalApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.hospital.HospitalApp.dto.DtoRecipe;
import com.hospital.HospitalApp.dto.DtoRecipeIU;

public interface IRecipeController {

	public ResponseEntity<DtoRecipe> saveRecipe(DtoRecipeIU dtoRecipeIU);
	public ResponseEntity<List<DtoRecipe>> getAllRecipes();
	public ResponseEntity<DtoRecipe> getRecipeById(Long id);
	public ResponseEntity<DtoRecipe> updateRecipe(Long id, DtoRecipeIU dtoRecipeIU);
	public ResponseEntity<Void> deleteRecipe(Long id);
	public ResponseEntity<DtoRecipe> getRecipeByAppointmentId(Long appointmentId);
}
