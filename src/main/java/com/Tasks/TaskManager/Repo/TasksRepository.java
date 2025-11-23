package com.Tasks.TaskManager.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Tasks.TaskManager.Entity.Tasks;
import com.Tasks.TaskManager.Entity.Users;

public interface TasksRepository extends JpaRepository<Tasks, Long>{

	List<Tasks> findAllByUser(Users user);

}
