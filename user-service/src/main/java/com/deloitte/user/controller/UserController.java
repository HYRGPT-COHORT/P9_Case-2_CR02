package com.deloitte.user.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.user.dto.IssueDTO;
import com.deloitte.user.dto.LoginRequestDTO;
import com.deloitte.user.dto.LoginResponseDTO;
import com.deloitte.user.dto.ResponseDTOALL;
import com.deloitte.user.entity.User;
import com.deloitte.user.exception.UnauthorizedAccessException;
import com.deloitte.user.exception.UserAlreadyExistsException;
import com.deloitte.user.exception.UserNotFoundException;
import com.deloitte.user.service.UserService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;




@RestController
@RequestMapping("/users")
@Validated
public class UserController 
{
	private UserService userService;
	@Autowired
	private ModelMapper modelMapper;
	

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	
	//1. getallusers
	@GetMapping("/")
	public ResponseEntity<?> getAllUsers()
	{
		List<User> users=userService.getAllUsers();
		if(users.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.OK)
			.body("no users have been registered");
		}
		List<ResponseDTOALL> des=users.stream()
				.map(user->modelMapper.map(user, ResponseDTOALL.class))
				.collect(Collectors.toList());
		return ResponseEntity.status(HttpStatus.OK).body(des);
	}
	//2. create a new user
	@PostMapping("/")
	public ResponseEntity<?> addUser(@Valid @RequestBody User user) throws UserAlreadyExistsException
	{
		Optional<User> addeduser=userService.addUser(user);
		if(addeduser.isPresent())
		{
			return ResponseEntity.status(HttpStatus.CREATED).
			body("user is sucessfully created with id "+addeduser.get().getUserid());
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("failed to create user");
	}
	//3. userlogin
	@PostMapping("/login")
	public ResponseEntity<?> userLogin(@Valid @RequestBody LoginRequestDTO loginrequestdto) throws UnauthorizedAccessException, UserNotFoundException
	{
		Optional<User> login=userService.validateLogin(loginrequestdto);
		if(login.isPresent())
		{
			LoginResponseDTO destination = modelMapper.map(login.get(), LoginResponseDTO.class);
			return ResponseEntity.ok(destination);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("invalid login details");
		
	}
	
	//4. getuserbyid
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(
			@PathVariable @Positive(message = "User ID must be positive") Integer id) throws UserNotFoundException
	{
		Optional<User> login=userService.getUserById(id);
		if(login.isPresent())
		{
			LoginResponseDTO loginresponsedto=new 
					LoginResponseDTO(login.get().getName(),
							login.get().getEmail(),
							login.get().getRole());
			return ResponseEntity.ok(loginresponsedto);
			
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found");
	}
	
	//5. get issues by specific userid
	@GetMapping("/{userid}/issues")
	public ResponseEntity<?> getIssuesByUserId(
			@PathVariable @Positive(message = "User ID must be positive") Integer userid)
	{
		List<IssueDTO> iss=userService.getIssuesByUserId(userid);
		if(iss.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.OK)
			.body("no issues found for the given id"+userid);
		}
		return ResponseEntity.ok(iss);
		
	}
	//6. get issues by username
	@GetMapping("username/{username}/issues")
	public ResponseEntity<?> getIssuesByUserName(
			@PathVariable @NotBlank(message = "Username is required") String username)
	{
		List<IssueDTO> iss=userService.getIssuesByUserName(username);
		if(iss.isEmpty())
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
				    .body("no issues found for the given username"+username);
		}
		return ResponseEntity.ok(iss);
		
	}
	
	
	
	

}
