package com.hospital.HospitalApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.hospital.HospitalApp.dto.DtoPatient;
import com.hospital.HospitalApp.dto.DtoPatientIU;

public interface IPatientController {

	public ResponseEntity<DtoPatient> savePatient(DtoPatientIU dtoPatientIU);
	public ResponseEntity<List<DtoPatient>> getAllPatients();
	public ResponseEntity<DtoPatient> getPatientsById(Long id);
	public ResponseEntity<DtoPatient> updatePatient(Long id, DtoPatientIU dtoPatientIU);
	public ResponseEntity<Void> deletePatient(Long id);
}
