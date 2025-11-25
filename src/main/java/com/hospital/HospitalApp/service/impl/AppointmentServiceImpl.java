package com.hospital.HospitalApp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.HospitalApp.dto.DtoAppointment;
import com.hospital.HospitalApp.dto.DtoAppointmentIU;
import com.hospital.HospitalApp.entities.Appointment;
import com.hospital.HospitalApp.entities.Doctor;
import com.hospital.HospitalApp.entities.Patient;
import com.hospital.HospitalApp.exception.ConflictException;
import com.hospital.HospitalApp.exception.NotFoundException;
import com.hospital.HospitalApp.mapstruct.AppointmentMapper;
import com.hospital.HospitalApp.repository.AppointmentRepository;
import com.hospital.HospitalApp.repository.DoctorRepository;
import com.hospital.HospitalApp.repository.PatientRepository;
import com.hospital.HospitalApp.service.IAppointmentService;

@Service
public class AppointmentServiceImpl implements IAppointmentService {
	@Autowired
	private AppointmentRepository appointmentRepository;
	
	@Autowired
	private AppointmentMapper mapper;
	@Autowired
	private DoctorRepository doctorRepository;
	@Autowired
	private PatientRepository patientRepository;

	@Override
	public DtoAppointment saveAppointment(DtoAppointmentIU dtoAppointmentIU) {
		if(appointmentRepository.existsByDoctorIdAndDate(dtoAppointmentIU.getDoctorId(), dtoAppointmentIU.getDate())) {
			throw new ConflictException("Bu doktora bu tarih ve saatte randevu zaten alınmış!");
		}
		Doctor doctor = doctorRepository.findById(dtoAppointmentIU.getDoctorId())
				.orElseThrow(() -> new NotFoundException("Doktor bulunamadı!"));
		Patient patient = patientRepository.findById(dtoAppointmentIU.getPatientId())
				.orElseThrow(() -> new NotFoundException("Hasta bulunamadı!"));
		
		Appointment appointment = mapper.toEntityCreate(dtoAppointmentIU);
		appointment.setDoctor(doctor);
		appointment.setPatient(patient);
		
		Appointment savedEntity = appointmentRepository.save(appointment);
		
		return mapper.toDto(savedEntity);
	}

	@Override
	public List<DtoAppointment> getAllAppointments() {
		List<Appointment> appointmentList = appointmentRepository.findAll();
		return mapper.toDtoList(appointmentList);
	}

	@Override
	public DtoAppointment getAppointmentById(Long id) {
		Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new NotFoundException("Randevu bulunamadı!"));
		return mapper.toDto(appointment);
	}

	@Override
	public DtoAppointment updateAppointment(Long id, DtoAppointmentIU dtoAppointmentIU) {
		Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new NotFoundException("Randevu bulunamadı!"));
		Doctor doctor = doctorRepository.findById(dtoAppointmentIU.getDoctorId())
				.orElseThrow(() -> new NotFoundException("Doktor bulunamadı: " + dtoAppointmentIU.getDoctorId()));
		Patient patient = patientRepository.findById(dtoAppointmentIU.getPatientId())
				.orElseThrow(() -> new NotFoundException("Hasta bulunamadı: " + dtoAppointmentIU.getPatientId()));
		
		if(appointmentRepository.existsByDoctorIdAndDate(dtoAppointmentIU.getDoctorId(), dtoAppointmentIU.getDate())) {
			throw new ConflictException("Bu doktora bu tarih ve saatte randevu zaten alınmış!");
		}
		
		appointment.setDoctor(doctor);
		appointment.setPatient(patient);
		appointment.setDate(dtoAppointmentIU.getDate());
		Appointment updatedEntry = appointmentRepository.save(appointment);
		return mapper.toDto(updatedEntry);
	}

	@Override
	public void deleteAppointment(Long id) {
		Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new NotFoundException("Randevu bulunamadı!"));
		appointmentRepository.delete(appointment);
		
	}

	@Override
	public List<DtoAppointment> getAppointmentsByDoctorName(String doctorName) {
		List<Appointment> list = appointmentRepository.findByDoctor_Name(doctorName);
		if(list.isEmpty()) {
			throw new NotFoundException("Bu isimde doktorun randevusu bulunamadı: " + doctorName);
		}
		return mapper.toDtoList(list);
	}

	@Override
	public List<DtoAppointment> getAppointmentsByPatientName(String patientName) {
		List<Appointment> list = appointmentRepository.findByPatient_Name(patientName);
		if(list.isEmpty()) {
			throw new NotFoundException("Bu isimde hastanın randevusu bulunamadı: " + patientName);
		}
		return mapper.toDtoList(list);
	}

}
