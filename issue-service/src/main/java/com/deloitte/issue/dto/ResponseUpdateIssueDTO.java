package com.deloitte.issue.dto;

import com.deloitte.issue.entity.Status;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ResponseUpdateIssueDTO {
	@NotNull(message = "Status is required")
	private Status status;
	
	@NotNull(message = "Assignee ID is required")
	@Positive(message = "Assignee ID must be positive")
	private Integer assigneeId;
	
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public Integer getAssigneeId() {
		return assigneeId;
	}
	public void setAssigneeId(Integer assigneeId) {
		this.assigneeId = assigneeId;
	}
	public ResponseUpdateIssueDTO() {
		super();
	}
}
