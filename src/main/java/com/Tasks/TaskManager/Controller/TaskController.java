package com.Tasks.TaskManager.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Tasks.TaskManager.DTO.TasksDto;
import com.Tasks.TaskManager.Service.TaskService;



@RestController
@RequestMapping("/api")
public class TaskController {

	@Autowired
	private TaskService service;
	
	@PostMapping("/{userId}/save")
	public ResponseEntity<TasksDto> saveTask(@PathVariable long userId, @RequestBody TasksDto taskDto) {
		
		return new ResponseEntity<>(service.saveTasks(taskDto, userId),HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{userId}/getTasks")
	public ResponseEntity<List<TasksDto>> getTasks(@PathVariable long userId){
		
		List<TasksDto> task = service.getAllTasks(userId);
		return new ResponseEntity<>(task, HttpStatus.OK	);
		
	}
	
	@GetMapping("/{userId}/get/{taskId}")
	public ResponseEntity<TasksDto> getTask(@PathVariable long userId, @PathVariable long taskId){
		
		TasksDto dto = service.getTasksByid(userId, taskId);
		return new ResponseEntity<>(dto, HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{userId}/get/{taskId}")
	public ResponseEntity<String> deleteTask(@PathVariable long userId, @PathVariable long taskId){
		
		service.deleteTasksByid(userId, taskId);
		return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
		
	}
}
