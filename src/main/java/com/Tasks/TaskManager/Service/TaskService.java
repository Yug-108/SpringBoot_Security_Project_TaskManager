package com.Tasks.TaskManager.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Tasks.TaskManager.DTO.TasksDto;
import com.Tasks.TaskManager.Entity.Tasks;
import com.Tasks.TaskManager.Entity.Users;
import com.Tasks.TaskManager.ErrorHandle.APIException;
import com.Tasks.TaskManager.ErrorHandle.TaskNotFoundException;
import com.Tasks.TaskManager.ErrorHandle.UserNotFoundException;
import com.Tasks.TaskManager.Repo.TasksRepository;
import com.Tasks.TaskManager.Repo.UserRepo;

@Service
public class TaskService {

	@Autowired
	private TasksRepository repo;
	
	@Autowired
	private UserRepo userRepo;
	
	public TasksDto saveTasks(TasksDto dto, long userId) {
		
		ModelMapper map = new ModelMapper();
		Users user = userRepo.findById(userId).orElseThrow(()-> new UserNotFoundException("User not found with id "+userId));
		Tasks tasks = map.map(dto, Tasks.class);
		tasks.setUser(user);
		Tasks savedTasks = repo.save(tasks);
		
		return map.map(tasks, TasksDto.class);
		
	}
	
	public List<TasksDto> getAllTasks(long userId){
		
		Users user = userRepo.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not found with id "+userId));
		List<Tasks> tasks = repo.findAllByUser(user);
		ModelMapper map = new ModelMapper();
		return tasks.stream().map((t)-> map.map(t, TasksDto.class)).collect(Collectors.toList());
		
		
		
	}
	
	public TasksDto getTasksByid(long userId,long taskId) {
		
		Users user = userRepo.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not found with id "+userId));
		Tasks task = repo.findById(taskId).orElseThrow(()->new TaskNotFoundException("Task Not found with id "+taskId));
		if(user.getId() != task.getUser().getId()) {
			throw new APIException("No Tasks");
		}
		ModelMapper map = new ModelMapper();
		return map.map(task,TasksDto.class);
		
	}

	public void deleteTasksByid(long userId,long taskId) {
		
		Users user = userRepo.findById(userId).orElseThrow(()-> new UserNotFoundException("User Not found with id "+userId));
		Tasks task = repo.findById(taskId).orElseThrow(()->new TaskNotFoundException("Task Not found with id "+taskId));
		if(user.getId() != task.getUser().getId()) {
			throw new APIException("No Tasks");
		}
		repo.deleteById(taskId);
		
	}
}
