package com.deloitte.project.controller;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.project.dto.IssueDTO;
import com.deloitte.project.dto.UpdateRequestDTO;
import com.deloitte.project.entity.Project;
import com.deloitte.project.exception.ProjectNotFoundException;
import com.deloitte.project.service.ProjectService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/projects")
@Validated
public class ProjectController {
	@Autowired
	ModelMapper modelmapper;
	@Autowired
	private ProjectService projectservice;
	//1. get project by id
	@GetMapping("{id}")
	public ResponseEntity<?> getProjectById(@PathVariable @Positive(message = "Project ID must be positive") Integer id) throws ProjectNotFoundException
	{
		Optional<Project> p = projectservice.getProjectById(id);
		if(p.isPresent())
		{
			return ResponseEntity.ok(p.get());
		}
		else {
			throw new ProjectNotFoundException("Project with id "+ id + " not found");
		}
		
	}
	//2. get all projects
	@GetMapping("/")
	public ResponseEntity<?> getAllProjects()
	{
		List<Project> projects=projectservice.getAllProjects();
		if(projects.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("no projects are there");
		}
		return ResponseEntity.ok(projects);
	}
	
	//3. update project details
	@PutMapping("/{id}")
	public ResponseEntity<?> updateProjectDetails(@PathVariable @Positive(message = "Project ID must be positive") Integer id,
			@Valid @RequestBody UpdateRequestDTO updateRequestDto) throws ProjectNotFoundException
	{
		
		Optional<Project> pro=projectservice.getProjectById(id);
		if(pro.isPresent())
		{
			modelmapper.map(updateRequestDto, pro.get());
			projectservice.update(pro.get());
			
			return ResponseEntity.ok().body("project with the id "+id+" is updated");
		}
		throw new ProjectNotFoundException("project not found to update try creating it");
	}
	//4. delete project by id
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProject(@PathVariable @Positive(message = "Project ID must be positive") Integer id) throws ProjectNotFoundException
	{
		if(projectservice.deleteProject(id))
		{
			return ResponseEntity.ok("project with the id "+id+"is deleted");
		}
		throw new ProjectNotFoundException("project not found to delete");
	}
	//5. create a new project
	@PostMapping("/")
	public ResponseEntity<?> addProject(@Valid @RequestBody Project p)
	{
		projectservice.addProject(p);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body("project added"+p.toString());
	}
	//6. retrieve issues with a specific project id
	@GetMapping("{projectId}/issues")
	public ResponseEntity<?> getIssuesByProjectId(@PathVariable @Positive(message = "Project ID must be positive") Integer projectId) throws ProjectNotFoundException
	{
		// Verify project exists first
		if(!projectservice.getProjectById(projectId).isPresent()) {
			throw new ProjectNotFoundException("Project with id " + projectId + " not found");
		}
		List<IssueDTO> iss=projectservice.getIssuesByProjectId(projectId);
		if(iss!=null)
			return ResponseEntity.ok(iss);
		throw new ProjectNotFoundException("no issues found for the given project id"+projectId);
		
	}
	//7. retrieve issues with a specific project name
	@GetMapping("/projectName/{projectname}/issues")
	public ResponseEntity<?> getIssuesByProjectName(@PathVariable @NotBlank(message = "Project name cannot be blank") String projectname) throws ProjectNotFoundException
	{
		List<IssueDTO> iss=projectservice.getIssuesByProjectName(projectname);
		if(iss!=null)
			return ResponseEntity.ok(iss);
		throw new ProjectNotFoundException("no issues found for the given project name"+projectname);
	}
	
	//8. retrieve projects by owner id
	@GetMapping("/owner/{ownerid}")
	public ResponseEntity<?> getIssuesByOwnerId(@PathVariable @Positive(message = "Owner ID must be positive") Integer ownerid) throws ProjectNotFoundException
	{
		List<IssueDTO> iss=projectservice.getIssuesByOwnerId(ownerid);
		if(iss!=null)
			return ResponseEntity.ok(iss);
		throw new ProjectNotFoundException("no issues found for the given owner id"+ownerid);
	}
	
	

}
