package com.deloitte.issue.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Issue {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int issueId;
	
	@NotBlank(message = "Summary is required")
	@Size(min = 5, max = 200, message = "Summary must be between 5 and 200 characters")
	private String summary;
	
	@Positive(message = "Project ID must be positive")
	private int projectId;
	
	@Size(max = 1000, message = "Description cannot exceed 1000 characters")
	private String description;
	
	@NotNull(message = "Priority is required")
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@Positive(message = "Assignee ID must be positive")
	private int assigneeId;
	
	@NotNull(message = "Status is required")
	@Enumerated(EnumType.STRING)
	private Status status;
	
	@NotNull(message = "Created date is required")
	private LocalDate createdOn;
	
	@NotNull(message = "Last updated date is required")
	private LocalDate lastUpdated;
	
	@Size(max = 20, message = "Tag cannot exceed 20 characters")
	private String tag;
	
	@Size(max = 20, message = "Sprint cannot exceed 20 characters")
	private String sprint;
	
	@Min(value = 1, message = "Story points must be at least 1")
	@Max(value = 13, message = "Story points cannot exceed 13")
	private int storyPoint;
	
	@NotNull(message = "Type is required")
	@Enumerated(EnumType.STRING)
	private Type type;
	
	@Positive(message = "Creator ID must be positive")
	private int createdBy;
	public int getIssueId() {
		return issueId;
	}
	public void setIssueId(int issueId) {
		this.issueId = issueId;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public int getProjectId() {
		return projectId;
	}
	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	public int getAssigneeId() {
		return assigneeId;
	}
	public void setAssigneeId(int assigneeId) {
		this.assigneeId = assigneeId;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public LocalDate getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDate getLastUpdated() {
		return lastUpdated;
	}
	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
	public String getTag() {
		return tag;
	}
	public void setTag(String tag) {
		this.tag = tag;
	}
	public String getSprint() {
		return sprint;
	}
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
	public int getStoryPoint() {
		return storyPoint;
	}
	public void setStoryPoint(int storyPoint) {
		this.storyPoint = storyPoint;
	}
	public Type getType() {
		return type;
	}
	public void setType(Type type) {
		this.type = type;
	}
	public int getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}
	public Issue(int issueId, String summary, int projectId, String description, Priority priority, int assigneeId,
			Status status, LocalDate createdOn, LocalDate lastUpdated, String tag, String sprint, int storyPoint,
			Type type, int createdBy) {
		super();
		this.issueId = issueId;
		this.summary = summary;
		this.projectId = projectId;
		this.description = description;
		this.priority = priority;
		this.assigneeId = assigneeId;
		this.status = status;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.tag = tag;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.type = type;
		this.createdBy = createdBy;
	}
	public Issue() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
