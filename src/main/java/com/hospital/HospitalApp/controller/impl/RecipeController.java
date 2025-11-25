package com.hospital.HospitalApp.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.HospitalApp.controller.IRecipeController;
import com.hospital.HospitalApp.dto.DtoRecipe;
import com.hospital.HospitalApp.dto.DtoRecipeIU;
import com.hospital.HospitalApp.service.IRecipeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/recipe")
public class RecipeController implements IRecipeController {
	@Autowired
	private IRecipeService recipeService;

	@PostMapping(path = "/save")
	@Override
	public ResponseEntity<DtoRecipe> saveRecipe(@RequestBody @Valid DtoRecipeIU dtoRecipeIU) {
		
		return ResponseEntity.status(HttpStatus.CREATED).body(recipeService.saveRecipe(dtoRecipeIU));
	}

	@GetMapping(path = "/list")
	@Override
	public ResponseEntity<List<DtoRecipe>> getAllRecipes() {
		return ResponseEntity.ok(recipeService.getAllRecipes());
	}

	@GetMapping(path = "/{id}")
	@Override
	public ResponseEntity<DtoRecipe> getRecipeById(@PathVariable(name = "id") Long id) {
		return ResponseEntity.ok(recipeService.getRecipeById(id));
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public ResponseEntity<DtoRecipe> updateRecipe(@PathVariable(name = "id") Long id, @RequestBody @Valid DtoRecipeIU dtoRecipeIU) {
		
		return ResponseEntity.ok(recipeService.updateRecipe(id, dtoRecipeIU));
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public ResponseEntity<Void> deleteRecipe(@PathVariable(name = "id") Long id) {
		recipeService.deleteRecipe(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping(path = "/byAppointment/{id}")
	@Override
	public ResponseEntity<DtoRecipe> getRecipeByAppointmentId(@PathVariable(name = "id") Long appointmentId) {
		return ResponseEntity.ok(recipeService.getRecipeByAppointmentId(appointmentId));
	}

}
