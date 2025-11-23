package com.Tasks.TaskManager.DTO;

public class TasksDto {

	
	private long id;
	private String taskName;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTaskName() {
		return taskName;
	}
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}
	public TasksDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public TasksDto(long id, String taskName) {
		super();
		this.id = id;
		this.taskName = taskName;
	}
	@Override
	public String toString() {
		return "TasksDto [id=" + id + ", taskName=" + taskName + "]";
	}
	
	
	
}
