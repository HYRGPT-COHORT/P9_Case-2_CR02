package com.deloitte.user.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.user.dto.IssueDTO;
import com.deloitte.user.dto.LoginRequestDTO;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.UnauthorizedAccessException;
import com.deloitte.user.exception.UserAlreadyExistsException;
import com.deloitte.user.exception.UserNotFoundException;
import com.deloitte.user.feign.IssueFeign;
import com.deloitte.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	
	@Autowired
	private UserRepository userrepository;

	private IssueFeign issueFeign;
	UserServiceImpl(IssueFeign issueFeign)
	{
		this.issueFeign=issueFeign;
	}
	@Override
	public Optional<User> addUser(User user) throws UserAlreadyExistsException {
		if (userrepository.findByEmail(user.getEmail()) != null) {
			throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists");
		}
		return Optional.of(userrepository.save(user));
	}

	@Override
	public List<User> getAllUsers() {
		return userrepository.findAll();
	}
	
	
	@Override
	public Optional<User> validateLogin(LoginRequestDTO loginrequestdto)
			throws UnauthorizedAccessException, UserNotFoundException {
		User user = userrepository.findByEmailAndPassword(loginrequestdto.getEmail(), loginrequestdto.getPassword());
		if (user != null) {
			if (user.getRole().equalsIgnoreCase(loginrequestdto.getRole())) {
				return Optional.of(user);
			} else {
				throw new UnauthorizedAccessException("Invalid credentials or role mismatch");
			}
		}
		throw new UserNotFoundException(
				"Invalid credentials. User with email " + loginrequestdto.getEmail() + " not found");
	}

	@Override
	public Optional<User> getUserById(Integer id) throws UserNotFoundException {
		Optional<User> user = userrepository.findById(id);
		if (user.isPresent()) {
			return user;
		}

		throw new UserNotFoundException("User does not exist with the given id: " + id);
	}

	@Override
	public List<IssueDTO> getIssuesByUserId(Integer userid) {
		try {
			List<IssueDTO> issues = issueFeign.getByAsigneeId(userid);
			return issues != null ? issues : Collections.emptyList();
		} catch (Exception e) {
			// Log the error and return empty list if Feign client fails
			return Collections.emptyList();
		}
	}
	@Override
	public List<IssueDTO> getIssuesByUserName(String username) {
		User user = userrepository.findByName(username);
		if (user == null) {
			return Collections.emptyList();
		}
		
		try {
			List<IssueDTO> issues = issueFeign.getByAsigneeId(user.getUserid());
			return issues != null ? issues : Collections.emptyList();
		} catch (Exception e) {
			// Log the error and return empty list if Feign client fails
			return Collections.emptyList();
		}
	}

}
