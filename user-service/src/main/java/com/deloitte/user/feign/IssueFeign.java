package com.deloitte.user.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.user.dto.IssueDTO;

@FeignClient(name="issue-service",url="${issue.service.url}")
public interface IssueFeign {
	@GetMapping("/issues/assignee/{asigneeid}")
	public List<IssueDTO> getByAsigneeId(@PathVariable("asigneeid")int asigneeid); 
}
