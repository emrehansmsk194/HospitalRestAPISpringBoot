package com.hospital.HospitalApp.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoAppointmentIU {

	private Long doctorId;
    private Long patientId;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm[:ss]")
    @NotNull(message = "Tarih ve Saat boş bırakılamaz!")
    @Future(message = "Randevu Tarihi geçmişte olamaz")
    private LocalDateTime date;
}
