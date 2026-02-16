package com.deloitte.issue.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.issue.dto.ResponseUpdateIssueDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.exception.IssueNotFoundException;

public interface IssueService {

	Optional<Issue> getIssueById(Integer id);

	List<Issue> getAllIssues();

	void updateIssue(Integer id, ResponseUpdateIssueDTO rsdto) throws IssueNotFoundException;

	void createIssue(Issue iss);

	List<Issue> getIssueByAssigneId(Integer asigneeid);

	List<Issue> getIssueByProjectId(Integer projectid);

	List<Issue> getIssuesByOwnerId(Integer ownerid);

}
