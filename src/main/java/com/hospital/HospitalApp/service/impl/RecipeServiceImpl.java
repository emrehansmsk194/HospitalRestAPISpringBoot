package com.hospital.HospitalApp.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.HospitalApp.dto.DtoMedicineIU;
import com.hospital.HospitalApp.dto.DtoRecipe;
import com.hospital.HospitalApp.dto.DtoRecipeIU;
import com.hospital.HospitalApp.entities.Appointment;
import com.hospital.HospitalApp.entities.Medicine;
import com.hospital.HospitalApp.entities.Recipe;
import com.hospital.HospitalApp.exception.NotFoundException;
import com.hospital.HospitalApp.mapstruct.RecipeMapper;
import com.hospital.HospitalApp.repository.AppointmentRepository;
import com.hospital.HospitalApp.repository.MedicineRepository;
import com.hospital.HospitalApp.repository.RecipeRepository;
import com.hospital.HospitalApp.service.IRecipeService;

import jakarta.transaction.Transactional;

@Service
public class RecipeServiceImpl implements IRecipeService {
	@Autowired
	private RecipeRepository recipeRepository;
	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private MedicineRepository medicineRepository;

	@Autowired
	private RecipeMapper mapper;

	@Override
	public DtoRecipe saveRecipe(DtoRecipeIU dtoRecipeIU) {
		Recipe recipe = new Recipe();
		Appointment appointment = appointmentRepository.findById(dtoRecipeIU.getAppointmentId())
				.orElseThrow(() -> new NotFoundException("Randevu bulunamadı!"));
		recipe.setAppointment(appointment);
		List<Medicine> medicines = new ArrayList<>();
		for (DtoMedicineIU dtoMedicine : dtoRecipeIU.getMedicines()) {
			Medicine med = new Medicine();
			med.setName(dtoMedicine.getName());
			med.setDosage(dtoMedicine.getDosage());
			med.setRecipe(recipe);

			medicines.add(med);
		}
		recipe.setDescription(dtoRecipeIU.getDescription());
		recipe.setMedicines(medicines);

		Recipe savedEntity = recipeRepository.save(recipe);
		return mapper.toDto(savedEntity);
	}

	@Override
	public List<DtoRecipe> getAllRecipes() {
		List<Recipe> recipeList = recipeRepository.findAll();
		return mapper.toDtoList(recipeList);
	}

	@Override
	public DtoRecipe getRecipeById(Long id) {
		Recipe recipe = recipeRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Reçete bulunamadı!"));
		return mapper.toDto(recipe);
	}

	@Transactional // delete işlemi için.
	@Override
	public DtoRecipe updateRecipe(Long id, DtoRecipeIU dtoRecipeIU) {
		Recipe recipe = recipeRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Reçete bulunamadı!"));
		Appointment appointment = appointmentRepository.findById(dtoRecipeIU.getAppointmentId())
				.orElseThrow(() -> new NotFoundException("Randevu bulunamadı!"));
		recipe.setAppointment(appointment);
		medicineRepository.deleteAllByRecipeId(recipe.getId()); // güncellemeden önce eski kayıtlari sileriz.
		recipe.getMedicines().clear();

		List<Medicine> medicines = new ArrayList<>();
		for (DtoMedicineIU dtoMedicine : dtoRecipeIU.getMedicines()) {
			Medicine med = new Medicine();
			med.setName(dtoMedicine.getName());
			med.setDosage(dtoMedicine.getDosage());
			med.setRecipe(recipe);

			medicines.add(med);
		}
		recipe.setDescription(dtoRecipeIU.getDescription());
		recipe.setMedicines(medicines);

		Recipe updatedEntry = recipeRepository.save(recipe);

		return mapper.toDto(updatedEntry);
	}

	@Transactional
	@Override
	public void deleteRecipe(Long id) {
		Recipe recipe = recipeRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Reçete bulunamadı!"));

		medicineRepository.deleteAllByRecipeId(recipe.getId()); 
		if (recipe.getAppointment() != null) { // Appointment referansını temizlemek gerekti önce.
			recipe.getAppointment().setRecipe(null);
		}
		recipeRepository.delete(recipe);
	}

	@Override
	public DtoRecipe getRecipeByAppointmentId(Long appointmentId) {
		
		Recipe recipe = recipeRepository.findByAppointmentId(appointmentId);

	    if (recipe == null) {
	        throw new NotFoundException("Bu randevuya ait reçete bulunamadı!");
	    }
		return mapper.toDto(recipe);
	}

}
