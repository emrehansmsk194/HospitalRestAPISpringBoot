package com.hospital.HospitalApp.exception;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data

public class ErrorResponse {
	private int status;
	private String message;
	private String path;

	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDateTime timestamp = LocalDateTime.now();

	public ErrorResponse(int status, String message, String path) {
		this.status = status;
		this.message = message;
		this.path = path;
	}

}
