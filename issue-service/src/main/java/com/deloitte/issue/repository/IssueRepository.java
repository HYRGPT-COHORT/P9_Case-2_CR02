package com.deloitte.issue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.issue.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer>{

	List<Issue> findByassigneeId(Integer asigneeid);

	List<Issue> findByprojectId(Integer projectid);

	List<Issue> findBycreatedBy(Integer ownerid);

}
