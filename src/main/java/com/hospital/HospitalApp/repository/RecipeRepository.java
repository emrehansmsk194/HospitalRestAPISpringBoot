package com.hospital.HospitalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.HospitalApp.entities.Recipe;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long>{

	Recipe findByAppointmentId(Long appointmentId);
}
