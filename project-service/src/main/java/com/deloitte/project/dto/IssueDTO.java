package com.deloitte.project.dto;

import java.time.LocalDate;

public class IssueDTO {
	
	private int issueId;
	private String summary;
	private int projectId;
	private String description;
	private Priority priority;
	private int assigneeId;
	private Status status;
	private LocalDate createdOn;
	private LocalDate lastUpdated;
	private String tag;
	private String sprint;
	private int storyPoint;
	private Type type;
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
	
	public IssueDTO(int issueId, String summary, int projectId, String description, Priority priority, int assigneeId,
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
	

	public IssueDTO() {
		super();
		// TODO Auto-generated constructor stub
	}


	public enum Priority {
		HIGH,
		MEDIUM,
		LOW
	}
	public enum Status {
		TODO,
		TESTING,
		DEVELOPMENT,
		COMPLETED
	}
	public enum Type {
		BUG,
		FEATURE,
		TASK
	}


}
