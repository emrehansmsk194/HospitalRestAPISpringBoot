package com.hospital.HospitalApp.service;

import java.util.List;

import com.hospital.HospitalApp.dto.DtoRecipe;
import com.hospital.HospitalApp.dto.DtoRecipeIU;

public interface IRecipeService {

	public DtoRecipe saveRecipe(DtoRecipeIU dtoRecipeIU);
	public List<DtoRecipe> getAllRecipes();
	public DtoRecipe getRecipeById(Long id);
	public DtoRecipe updateRecipe(Long id, DtoRecipeIU dtoRecipeIU);
	public void deleteRecipe(Long id);
	public DtoRecipe getRecipeByAppointmentId(Long appointmentId);
}
