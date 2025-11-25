package com.hospital.HospitalApp.service;

import java.util.List;

import com.hospital.HospitalApp.dto.DtoAppointment;
import com.hospital.HospitalApp.dto.DtoAppointmentIU;

public interface IAppointmentService {

	public DtoAppointment saveAppointment(DtoAppointmentIU dtoAppointmentIU);
	public List<DtoAppointment> getAllAppointments();
	public DtoAppointment getAppointmentById(Long id);
	public DtoAppointment updateAppointment(Long id, DtoAppointmentIU dtoAppointmentIU);
	public void deleteAppointment(Long id);
	public List<DtoAppointment> getAppointmentsByDoctorName(String doctorName);
	public List<DtoAppointment> getAppointmentsByPatientName(String patientName);
}
