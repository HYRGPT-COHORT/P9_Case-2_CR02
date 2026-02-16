package com.deloitte.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.project.dto.IssueDTO;
import com.deloitte.project.entity.Project;
import com.deloitte.project.exception.ProjectNotFoundException;
import com.deloitte.project.feign.IssueFeign;
import com.deloitte.project.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService{
    
	@Autowired
	private ProjectRepository projectepository;
	@Autowired
	private IssueFeign issueFeign;
	@Override
	public Optional<Project> getProjectById(Integer id) {
		
		return projectepository.findById(id);
	}

	@Override
	public List<Project> getAllProjects() {
		
		return projectepository.findAll();
	}

	@Override
	public boolean deleteProject(Integer id) throws ProjectNotFoundException {
		if(projectepository.existsById(id))
		{
			projectepository.deleteById(id);
			return true;
		}
		throw new ProjectNotFoundException("no project found to delete");
	}

	@Override
	public void addProject(Project p) {
		projectepository.save(p);
		
	}

	@Override
	public void update(Project p) {
		projectepository.save(p);

		
	}

	@Override
	public List<IssueDTO> getIssuesByProjectId(Integer projectId) {
		return issueFeign.getByProjectId(projectId);
		
	}

	@Override
	public List<IssueDTO> getIssuesByProjectName(String projectname) {
		Project pro=projectepository.findByProjectName(projectname)
				.orElseThrow(() -> new RuntimeException("Project with name '" + projectname + "' not found"));
		return issueFeign.getByProjectId(pro.getProjectId());
	}

	@Override
	public List<IssueDTO> getIssuesByOwnerId(Integer ownerid) {
		return issueFeign.getByOwnerId(ownerid);
	}

}
