package com.hospital.HospitalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.hospital.HospitalApp.entities.Medicine;

import jakarta.transaction.Transactional;

public interface MedicineRepository  extends JpaRepository<Medicine, Long>{
	
	@Modifying // Bu delete veya update sorgusudur.
	@Transactional // Bu method bir transaction içinde çalışmalıdır.
	void deleteAllByRecipeId(Long recipeId);

}
