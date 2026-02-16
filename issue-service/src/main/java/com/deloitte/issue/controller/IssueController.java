package com.deloitte.issue.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.issue.dto.ResponseUpdateIssueDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.exception.IssueNotFoundException;
import com.deloitte.issue.service.IssueService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;


@RestController
@RequestMapping("/issues")
@Validated
public class IssueController 
{
	@Autowired
	private IssueService issueService;
	
	//1. get IssueById
	@GetMapping("/{id}")
	public ResponseEntity<?> getIssueById(@PathVariable @Positive(message = "Issue ID must be positive") Integer id) throws IssueNotFoundException
	{
		Optional<Issue> iss=issueService.getIssueById(id);
		if(iss.isPresent())
		{
			return ResponseEntity.ok(iss.get());
		}
		throw new IssueNotFoundException("issue with the id not found"+id);
		
	}
	//2. update issue
	@PutMapping("/{id}")
	public ResponseEntity<?> updateIssue(@PathVariable @Positive(message = "Issue ID must be positive") Integer id, @Valid @RequestBody ResponseUpdateIssueDTO rsdto) throws IssueNotFoundException
	{
		
		issueService.updateIssue(id,rsdto);
		return ResponseEntity.status(HttpStatus.OK).body("updated issue sucessfully with asignee id "+rsdto.getAssigneeId()+" and status as "+rsdto.getStatus());
		
		
	}
	//3. get all issues
	@GetMapping("/")
	public ResponseEntity<?> getAllIssues()
	{
		List<Issue> issues=issueService.getAllIssues();
		if(issues.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT).
			body("no issues have been created");
		}
		return  ResponseEntity.ok(issues);
		
	}
	//4. create a new issue
	@PostMapping("/")
	public ResponseEntity<?> createIssue(@Valid @RequestBody Issue iss)
	{
		issueService.createIssue(iss);
		return ResponseEntity.ok("issue has been created sucessfully");
		
	}
	//5.Retrieve issues within a specific project by project –ID
	@GetMapping("/project/{projectid}")
	public List<Issue> getByProjectId(@PathVariable @Positive(message = "Project ID must be positive") Integer projectid) throws IssueNotFoundException
	{
		List<Issue> iss=issueService.getIssueByProjectId(projectid);
		if(!iss.isEmpty())
		{
			return iss;
		}
		throw new IssueNotFoundException("issues not found with the project id"+projectid);
	}
	//6.Retrieve issues owned by a specific user by owner-ID
	@GetMapping("/owner/{ownerid}")
	public List<Issue> getByOwnerId(@PathVariable @Positive(message = "Owner ID must be positive") Integer ownerid) throws IssueNotFoundException
	{
		List<Issue> iss=issueService.getIssuesByOwnerId(ownerid);
		if(!iss.isEmpty())
			return iss;
		throw new IssueNotFoundException("issues not found with the project id"+ownerid);
	}
	
	//7.Retrieve issues assigned to a specific user-id/AssigneId
	@GetMapping("/assignee/{asigneeid}")
	public List<Issue> getByAsigneeId(@PathVariable @Positive(message = "Assignee ID must be positive") Integer asigneeid) throws IssueNotFoundException
	{
		List<Issue> iss=issueService.getIssueByAssigneId(asigneeid);
		if(!iss.isEmpty())
		{
			return iss;
		}
		throw new IssueNotFoundException
		("there are no issues that are mapped to given assignee id"+asigneeid);
	}
	

}
