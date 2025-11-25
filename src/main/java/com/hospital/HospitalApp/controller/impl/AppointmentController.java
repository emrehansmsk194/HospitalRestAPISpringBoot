package com.hospital.HospitalApp.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.HospitalApp.controller.IAppointmentController;
import com.hospital.HospitalApp.dto.DtoAppointment;
import com.hospital.HospitalApp.dto.DtoAppointmentIU;
import com.hospital.HospitalApp.service.IAppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("rest/api/appointment")
public class AppointmentController implements IAppointmentController {
	@Autowired
	private IAppointmentService appointmentService;
	
	@PostMapping(path = "/save")
	@Override
	public ResponseEntity<DtoAppointment> saveAppointment(@RequestBody @Valid DtoAppointmentIU dtoAppointmentIU) {
		
		return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.saveAppointment(dtoAppointmentIU));
	}

	@GetMapping(path = "/list")
	@Override
	public ResponseEntity<List<DtoAppointment>> getAllAppointments() {
		
		return ResponseEntity.ok(appointmentService.getAllAppointments());
	}

	@GetMapping(path = "/{id}")
	@Override
	public ResponseEntity<DtoAppointment> getAppointmentById(@PathVariable(name = "id") Long id) {
		return ResponseEntity.ok(appointmentService.getAppointmentById(id));
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public ResponseEntity<DtoAppointment> updateAppointment(@PathVariable(name = "id") Long id, @RequestBody @Valid DtoAppointmentIU dtoAppointmentIU) {
		
		return ResponseEntity.ok(appointmentService.updateAppointment(id, dtoAppointmentIU));
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public ResponseEntity<Void> deleteAppointment(@PathVariable(name = "id") Long id) {
		appointmentService.deleteAppointment(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping(path = "/list/{name}")
	@Override
	public ResponseEntity<List<DtoAppointment>> getAppointmentsByDoctorName(@PathVariable(name = "name") String doctorName) {
		
		return ResponseEntity.ok(appointmentService.getAppointmentsByDoctorName(doctorName));
	}

	@GetMapping(path = "/list/patient/{name}")
	@Override
	public ResponseEntity<List<DtoAppointment>> getAppointmentsByPatientName(@PathVariable(name = "name") String patientName) {
		return ResponseEntity.ok(appointmentService.getAppointmentsByPatientName(patientName));
	}

}
