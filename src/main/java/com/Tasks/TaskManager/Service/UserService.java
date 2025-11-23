package com.Tasks.TaskManager.Service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tasks.TaskManager.DTO.UserDto;
import com.Tasks.TaskManager.Entity.Users;
import com.Tasks.TaskManager.Repo.UserRepo;

@Service
public class UserService {
	@Autowired
	private UserRepo repo;

	public UserDto saveUsers(UserDto userDto) {
		ModelMapper map = new ModelMapper();
		Users savedUser = repo.save(map.map(userDto, Users.class));
		
		return map.map(savedUser, UserDto.class);
		
		
	}
}
