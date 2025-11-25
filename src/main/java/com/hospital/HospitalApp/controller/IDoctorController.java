package com.hospital.HospitalApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.hospital.HospitalApp.dto.DtoDoctor;
import com.hospital.HospitalApp.dto.DtoDoctorIU;

public interface IDoctorController {

	ResponseEntity<DtoDoctor> saveDoctor(DtoDoctorIU dtoDoctorIU);
	ResponseEntity<List<DtoDoctor>> getAllDoctors();
	ResponseEntity<DtoDoctor> getDoctorById(Long id);
	ResponseEntity<DtoDoctor> updateDoctor(Long id, DtoDoctorIU dtoDoctorIU);
	ResponseEntity<?> deleteDoctor(Long id);
}
