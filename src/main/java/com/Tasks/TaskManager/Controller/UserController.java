package com.Tasks.TaskManager.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tasks.TaskManager.DTO.LoginDto;
import com.Tasks.TaskManager.DTO.UserDto;
import com.Tasks.TaskManager.Security.JWTService;
import com.Tasks.TaskManager.Service.UserRepoService;
import com.Tasks.TaskManager.Service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService service;

	@Autowired
	private PasswordEncoder encode;
	
	@Autowired
	private JWTService jwt;
	
	@Autowired
	private AuthenticationManager auth;
	
	@Autowired
	private UserRepoService repoService;
	
	@PostMapping("/save")
	public ResponseEntity<UserDto> saveUser(@Valid @RequestBody UserDto user){
		user.setPassword( encode.encode(user.getPassword()));
		UserDto saveduser = service.saveUsers(user);
		return new ResponseEntity<>(saveduser,HttpStatus.CREATED);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginDto dto){
		
		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(dto.getEmail(),dto.getPassword());
		try {
			if(auth.authenticate(token).isAuthenticated()) {
				return new ResponseEntity<String>("Authenticated Successfull, token = "+jwt.generateToken(repoService.loadUserByUsername(dto.getEmail())) , HttpStatus.OK);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return new ResponseEntity<>("Invalid Credentials, Authenticated not Successfull" , HttpStatus.BAD_REQUEST);
		
		
		
	}
	
}
