package com.hospital.HospitalApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.HospitalApp.entities.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {

}
