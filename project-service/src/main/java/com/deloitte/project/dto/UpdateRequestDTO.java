package com.deloitte.project.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class UpdateRequestDTO {
	@NotNull(message = "Owner ID is required")
	@Positive(message = "Owner ID must be positive")
	private int ownerId;
	
	@NotBlank(message = "Project name is required")
	@Size(min = 3, max = 100, message = "Project name must be between 3 and 100 characters")
	private String projectName;
	
	@NotNull(message = "Start date is required")
	private LocalDate start_date;
	
	@NotNull(message = "End date is required")
	private LocalDate end_date;
	public int getOwnerId() {
		return ownerId;
	}
	public void setOwnerId(int ownerId) {
		this.ownerId = ownerId;
	}
	public String getProjectName() {
		return projectName;
	}
	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}
	public LocalDate getStart_date() {
		return start_date;
	}
	public void setStart_date(LocalDate start_date) {
		this.start_date = start_date;
	}
	public LocalDate getEnd_date() {
		return end_date;
	}
	public void setEnd_date(LocalDate end_date) {
		this.end_date = end_date;
	}
	public UpdateRequestDTO(int ownerId, String projectName, LocalDate start_date, LocalDate end_date) {
		super();
		this.ownerId = ownerId;
		this.projectName = projectName;
		this.start_date = start_date;
		this.end_date = end_date;
	}
	public UpdateRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
