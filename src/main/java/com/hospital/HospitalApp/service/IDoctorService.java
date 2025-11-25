package com.hospital.HospitalApp.service;

import java.util.List;

import com.hospital.HospitalApp.dto.DtoDoctor;
import com.hospital.HospitalApp.dto.DtoDoctorIU;

public interface IDoctorService {

	public DtoDoctor saveDoctor(DtoDoctorIU dtoDoctorIU);
	public List<DtoDoctor> getAllDoctors();
	public DtoDoctor getDoctorById(Long id);
	public DtoDoctor updateDoctor(Long id,DtoDoctorIU dtoDoctorIU);
	public void deleteDoctor(Long id);
}
