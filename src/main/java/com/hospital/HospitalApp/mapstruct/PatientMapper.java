package com.hospital.HospitalApp.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.hospital.HospitalApp.dto.DtoPatient;
import com.hospital.HospitalApp.dto.DtoPatientIU;
import com.hospital.HospitalApp.entities.Patient;

@Mapper(componentModel = "spring")
public interface PatientMapper extends BaseMapper<Patient, DtoPatient, DtoPatientIU> {
	

}
