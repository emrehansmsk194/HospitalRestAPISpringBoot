package com.hospital.HospitalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.HospitalApp.entities.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}
