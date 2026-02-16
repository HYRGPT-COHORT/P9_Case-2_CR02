package com.deloitte.user.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.user.dto.IssueDTO;
import com.deloitte.user.dto.LoginRequestDTO;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.UnauthorizedAccessException;
import com.deloitte.user.exception.UserAlreadyExistsException;
import com.deloitte.user.exception.UserNotFoundException;

public interface UserService {

	
	Optional<User> addUser(User user) throws UserAlreadyExistsException;

	List<User> getAllUsers();

	Optional<User> validateLogin(LoginRequestDTO loginrequestdto) throws UnauthorizedAccessException, UserNotFoundException;

	Optional<User> getUserById(Integer id) throws UserNotFoundException;

	List<IssueDTO> getIssuesByUserId(Integer userid);

	List<IssueDTO> getIssuesByUserName(String username);

}
