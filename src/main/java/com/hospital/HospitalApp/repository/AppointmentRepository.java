package com.hospital.HospitalApp.repository;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.HospitalApp.entities.Appointment;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	boolean existsByDoctorIdAndDate(Long doctorId, LocalDateTime time);
	List<Appointment> findByDoctor_Name(String doctorName);
	List<Appointment> findByPatient_Name(String patientName);

}
