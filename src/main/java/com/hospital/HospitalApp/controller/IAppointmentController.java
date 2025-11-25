package com.hospital.HospitalApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.hospital.HospitalApp.dto.DtoAppointment;
import com.hospital.HospitalApp.dto.DtoAppointmentIU;

public interface IAppointmentController {

	public ResponseEntity<DtoAppointment> saveAppointment(DtoAppointmentIU dtoAppointmentIU);
	public ResponseEntity<List<DtoAppointment>> getAllAppointments();
	public ResponseEntity<DtoAppointment> getAppointmentById(Long id);
	public ResponseEntity<DtoAppointment> updateAppointment(Long id, DtoAppointmentIU dtoAppointmentIU);
	public ResponseEntity<Void> deleteAppointment(Long id);
	public ResponseEntity<List<DtoAppointment>> getAppointmentsByDoctorName(String doctorName);
	public ResponseEntity<List<DtoAppointment>> getAppointmentsByPatientName(String patientName);

	
}
