package com.hospital.HospitalApp.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.HospitalApp.controller.IPatientController;
import com.hospital.HospitalApp.dto.DtoPatient;
import com.hospital.HospitalApp.dto.DtoPatientIU;
import com.hospital.HospitalApp.service.IPatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/patient")
public class PatientController implements IPatientController {
	@Autowired
	private IPatientService patientService;

	@Override
	@PostMapping(path = "/save")
	public ResponseEntity<DtoPatient> savePatient(@Valid @RequestBody DtoPatientIU dtoPatientIU) {
	
		return ResponseEntity.ok(patientService.savePatient(dtoPatientIU));
	}

	@Override
	@GetMapping(path = "/list")
	public ResponseEntity<List<DtoPatient>> getAllPatients() {
		
		return ResponseEntity.ok(patientService.getAllPatients());
	}

	@Override
	@GetMapping(path = "/{id}")
	public ResponseEntity<DtoPatient> getPatientsById(@PathVariable(name = "id") Long id) {

		return ResponseEntity.ok(patientService.getPatientById(id));
	}

	@Override
	@PutMapping(path="/update/{id}")
	public ResponseEntity<DtoPatient> updatePatient(@PathVariable(name = "id") Long id, @RequestBody @Valid DtoPatientIU dtoPatientIU) {
		
		return ResponseEntity.ok(patientService.updatePatient(id, dtoPatientIU));
	}

	@Override
	@DeleteMapping(path = "delete/{id}")
	public ResponseEntity<Void> deletePatient(@PathVariable(name = "id") Long id) {
		patientService.deletePatient(id);
		return ResponseEntity.noContent().build();
	}
	

	

}
