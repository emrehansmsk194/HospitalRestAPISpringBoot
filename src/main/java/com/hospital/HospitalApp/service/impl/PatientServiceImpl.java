package com.hospital.HospitalApp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.HospitalApp.dto.DtoPatient;
import com.hospital.HospitalApp.dto.DtoPatientIU;
import com.hospital.HospitalApp.entities.Patient;
import com.hospital.HospitalApp.exception.NotFoundException;
import com.hospital.HospitalApp.mapstruct.PatientMapper;
import com.hospital.HospitalApp.repository.PatientRepository;
import com.hospital.HospitalApp.service.IPatientService;

@Service
public class PatientServiceImpl implements IPatientService{
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private PatientMapper mapper;

	@Override
	public DtoPatient savePatient(DtoPatientIU dtoPatientIU) {
		Patient patient = mapper.toEntityCreate(dtoPatientIU);
		Patient savedEntity = patientRepository.save(patient);
		return mapper.toDto(savedEntity);
	}

	@Override
	public List<DtoPatient> getAllPatients() {
		List<Patient> patientsList = patientRepository.findAll();
		return mapper.toDtoList(patientsList);
	}

	@Override
	public DtoPatient getPatientById(Long id) {
		Patient patient = patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Hasta bulunamadı!"));
		return mapper.toDto(patient);
	}

	@Override
	public DtoPatient updatePatient(Long id, DtoPatientIU dtoPatientIU) {
		Patient patient = patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Hasta bulunamadı!"));
		mapper.updateFromDto(dtoPatientIU, patient);
		Patient updatedPatient = patientRepository.save(patient);
		return mapper.toDto(updatedPatient);
	}

	@Override
	public void deletePatient(Long id) {
		Patient patient = patientRepository.findById(id).orElseThrow(() -> new NotFoundException("Hasta bulunamadı!"));
		patientRepository.delete(patient);
	}

}
