package com.hospital.HospitalApp.mapstruct;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.hospital.HospitalApp.dto.DtoRecipe;
import com.hospital.HospitalApp.dto.DtoRecipeIU;
import com.hospital.HospitalApp.entities.Recipe;

@Mapper(componentModel = "spring")
public interface RecipeMapper extends BaseMapper<Recipe, DtoRecipe, DtoRecipeIU>{

	@Override
	@Mapping(source = "appointment.id", target = "appointmentId")
	DtoRecipe toDto(Recipe entity);
}
