package com.deloitte.user.dto;

import java.time.LocalDate;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class ResponseIssueDTO {
	
	private int Issue_Id;
	private String summary;
	private int project_id;
	private String description;
	private Priority priority;
	private int assignee_id;
	private Status status;
	private LocalDate createdOn;
	private LocalDate lastUpdated;
	@Enumerated(EnumType.STRING)
	private Tag tag;
	private String sprint;
	private int story_point;
	@Enumerated(EnumType.STRING)
	private Type type;
	public int getIssue_Id() {
		return Issue_Id;
	}
	public void setIssue_Id(int issue_Id) {
		Issue_Id = issue_Id;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public int getProject_id() {
		return project_id;
	}
	public void setProject_id(int project_id) {
		this.project_id = project_id;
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
	public int getAssignee_id() {
		return assignee_id;
	}
	public void setAssignee_id(int assignee_id) {
		this.assignee_id = assignee_id;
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
	public Tag getTag() {
		return tag;
	}
	public void setTag(Tag tag) {
		this.tag = tag;
	}
	public String getSprint() {
		return sprint;
	}
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
	public int getStory_point() {
		return story_point;
	}
	public void setStory_point(int story_point) {
		this.story_point = story_point;
	}
	public Type getType() {
		return type;
	}
	public void setType(Type type) {
		this.type = type;
	}
	public ResponseIssueDTO(int issue_Id, String summary, int project_id, String description, Priority priority, int assignee_id,
			Status status, LocalDate createdOn, LocalDate lastUpdated, Tag tag, String sprint, int story_point,
			Type type) {
		super();
		Issue_Id = issue_Id;
		this.summary = summary;
		this.project_id = project_id;
		this.description = description;
		this.priority = priority;
		this.assignee_id = assignee_id;
		this.status = status;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.tag = tag;
		this.sprint = sprint;
		this.story_point = story_point;
		this.type = type;
	}
	public ResponseIssueDTO() {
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
	public enum Tag {

		Authentication,
		Payment,
		UserManagement,
		Notifications,
		DataExport,
		Analytics,
		Mobile,
		API,
		UI_UX,
	}
	public enum Type {
		BUG,
		FEATURE,
		TASK


	}
	
}
