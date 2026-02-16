package com.deloitte.project.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.project.dto.IssueDTO;



@FeignClient(name="issue-service",url="${issue.service.url}")
public interface IssueFeign {
	@GetMapping("/issues/project/{projectid}")
	public List<IssueDTO> getByProjectId(@PathVariable ("projectid") int projectid);
	@GetMapping("issues/owner/{ownerid}")
	public List<IssueDTO> getByOwnerId(@PathVariable ("ownerid") int ownerid);

}
