package com.Tasks.TaskManager.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Tasks.TaskManager.Entity.Users;

public interface UserRepo extends JpaRepository<Users,Long>{
	public Optional<Users> findByEmail(String email);
}
