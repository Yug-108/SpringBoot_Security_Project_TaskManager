package com.Tasks.TaskManager.Service;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Tasks.TaskManager.Entity.Users;
import com.Tasks.TaskManager.ErrorHandle.UserNotFoundException;
import com.Tasks.TaskManager.Repo.UserRepo;


@Service
public class UserRepoService implements UserDetailsService{

	@Autowired
	private UserRepo userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users u = userRepo.findByEmail(username).orElseThrow(()-> new UserNotFoundException("User not found..."));
		Set<String> s = new HashSet<>();
		s.add("Admin");
		return new User(u.getEmail(),u.getPassword(),change(s));
	}
	
	public Collection<? extends GrantedAuthority> change(Set<String> roles){
		
		return roles.stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toList());
		
	}

	
}
