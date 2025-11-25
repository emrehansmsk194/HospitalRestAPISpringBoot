package com.hospital.HospitalApp.service;

import java.util.List;

import com.hospital.HospitalApp.dto.DtoPatient;
import com.hospital.HospitalApp.dto.DtoPatientIU;

public interface IPatientService {

	public DtoPatient savePatient(DtoPatientIU dtoPatientIU);
	public List<DtoPatient> getAllPatients();
	public DtoPatient getPatientById(Long id);
	public DtoPatient updatePatient(Long id, DtoPatientIU dtoPatientIU);
	public void deletePatient(Long id);
}
