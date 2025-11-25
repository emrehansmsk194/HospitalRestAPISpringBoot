package com.hospital.HospitalApp.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.hospital.HospitalApp.dto.DtoDoctor;
import com.hospital.HospitalApp.dto.DtoDoctorIU;
import com.hospital.HospitalApp.entities.Doctor;
import com.hospital.HospitalApp.exception.NotFoundException;
import com.hospital.HospitalApp.mapstruct.DoctorMapper;
import com.hospital.HospitalApp.repository.DoctorRepository;
import com.hospital.HospitalApp.service.IDoctorService;

import lombok.Delegate;

@Service
public class DoctorServiceImpl implements IDoctorService{
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private DoctorMapper mapper;
	
	@Override
	public DtoDoctor saveDoctor(DtoDoctorIU dtoDoctorIU) {
		Doctor doctor = mapper.toEntityCreate(dtoDoctorIU);
		Doctor savedEntity = doctorRepository.save(doctor);
		return mapper.toDto(savedEntity);
	}

	@Override
	public List<DtoDoctor> getAllDoctors() {
		List<Doctor> doctors = doctorRepository.findAll();
		List<DtoDoctor> dtoList = mapper.toDtoList(doctors);
		return dtoList;
	}

	@Override
	public DtoDoctor getDoctorById(Long id) {
		Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new NotFoundException("Doktor bulunamadı!"));
		return mapper.toDto(doctor);
	}

	@Override
	public DtoDoctor updateDoctor(Long id, DtoDoctorIU dtoDoctorIU) {
		Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new NotFoundException("Doktor bulunamadı!"));
		mapper.updateFromDto(dtoDoctorIU, doctor);
		Doctor updatedDoctor = doctorRepository.save(doctor);
		return mapper.toDto(updatedDoctor);
	}

	
	@Override
	public void deleteDoctor(Long id) {
		Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new NotFoundException("Doktor bulunamadı!"));
		doctorRepository.delete(doctor);
	}

}
