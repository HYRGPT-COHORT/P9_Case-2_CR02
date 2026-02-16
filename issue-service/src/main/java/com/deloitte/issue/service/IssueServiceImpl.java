package com.deloitte.issue.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.issue.dto.ResponseUpdateIssueDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.exception.IssueNotFoundException;
import com.deloitte.issue.repository.IssueRepository;
@Service
public class IssueServiceImpl implements IssueService {
	
	@Autowired
	private IssueRepository issueRepository;

	@Override
	public Optional<Issue> getIssueById(Integer id) {
		return issueRepository.findById(id);
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public void updateIssue(Integer id, ResponseUpdateIssueDTO rsdto) throws IssueNotFoundException {
		Optional<Issue> iss = issueRepository.findById(id);
		if(iss.isPresent()) {
			Issue issue = iss.get();
			issue.setStatus(rsdto.getStatus());
			issue.setAssigneeId(rsdto.getAssigneeId());
			issueRepository.save(issue);
		} else {
			throw new IssueNotFoundException("issue with the given id "+id+"not found");
		}
	}

	@Override
	public void createIssue(Issue iss) {
		issueRepository.save(iss);
	}

	@Override
	public List<Issue> getIssueByAssigneId(Integer asigneeid) {
		return issueRepository.findByassigneeId(asigneeid);
	}

	@Override
	public List<Issue> getIssueByProjectId(Integer projectid) {
		return issueRepository.findByprojectId(projectid);
	}

	@Override
	public List<Issue> getIssuesByOwnerId(Integer ownerid) {
		return issueRepository.findBycreatedBy(ownerid);
	}

}
