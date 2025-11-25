package com.hospital.HospitalApp.mapstruct;

import org.mapstruct.Mapper;

import com.hospital.HospitalApp.dto.DtoDoctor;
import com.hospital.HospitalApp.dto.DtoDoctorIU;
import com.hospital.HospitalApp.entities.Doctor;

@Mapper(componentModel = "spring")
public interface DoctorMapper extends BaseMapper<Doctor, DtoDoctor, DtoDoctorIU>{
	

}
