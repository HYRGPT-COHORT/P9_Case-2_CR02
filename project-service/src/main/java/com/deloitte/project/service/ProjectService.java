package com.deloitte.project.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.project.dto.IssueDTO;
import com.deloitte.project.entity.Project;
import com.deloitte.project.exception.ProjectNotFoundException;

public interface ProjectService {

	Optional<Project> getProjectById(Integer id);

	List<Project> getAllProjects();

	boolean deleteProject(Integer id) throws ProjectNotFoundException;

	void addProject(Project p);

	 void update(Project p);

	 List<IssueDTO> getIssuesByProjectId(Integer projectId);

	 List<IssueDTO> getIssuesByProjectName(String projectname);

	 List<IssueDTO> getIssuesByOwnerId(Integer ownerid);

}
