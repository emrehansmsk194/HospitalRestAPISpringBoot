package com.hospital.HospitalApp.mapstruct;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.hospital.HospitalApp.dto.DtoAppointment;
import com.hospital.HospitalApp.dto.DtoAppointmentIU;
import com.hospital.HospitalApp.entities.Appointment;

@Mapper(componentModel = "spring")
public interface AppointmentMapper extends BaseMapper<Appointment,DtoAppointment, DtoAppointmentIU> {

	@Override
	@Mapping(source = "doctor.name", target = "doctorName")
	@Mapping(source = "patient.name", target = "patientName")
	DtoAppointment toDto(Appointment appointment);

}
