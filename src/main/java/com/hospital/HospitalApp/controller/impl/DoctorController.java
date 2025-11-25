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

import com.hospital.HospitalApp.controller.IDoctorController;
import com.hospital.HospitalApp.dto.DtoDoctor;
import com.hospital.HospitalApp.dto.DtoDoctorIU;
import com.hospital.HospitalApp.service.IDoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/doctor")
public class DoctorController implements IDoctorController {
	@Autowired
	private IDoctorService doctorService;

	@PostMapping(path = "/save")
	@Override
	public ResponseEntity<DtoDoctor> saveDoctor(@Valid @RequestBody DtoDoctorIU dtoDoctorIU) {
		
		return ResponseEntity.ok(doctorService.saveDoctor(dtoDoctorIU));
	}

	@GetMapping(path = "/list")
	@Override
	public ResponseEntity<List<DtoDoctor>> getAllDoctors() {
	
		return ResponseEntity.ok(doctorService.getAllDoctors());
	}

	@GetMapping(path = "/{id}")
	@Override
	public ResponseEntity<DtoDoctor> getDoctorById(@PathVariable(name = "id") Long id) {
		
		return ResponseEntity.ok(doctorService.getDoctorById(id));
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public ResponseEntity<DtoDoctor> updateDoctor(@PathVariable(name = "id") Long id, @Valid @RequestBody DtoDoctorIU dtoDoctorIU) {
		
		return ResponseEntity.ok(doctorService.updateDoctor(id, dtoDoctorIU));
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public ResponseEntity<Void> deleteDoctor(@PathVariable(name = "id") Long id) {
		
		doctorService.deleteDoctor(id);
		return ResponseEntity.noContent().build();
	}

}
