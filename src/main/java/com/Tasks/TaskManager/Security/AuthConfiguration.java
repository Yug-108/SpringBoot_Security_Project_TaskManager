package com.Tasks.TaskManager.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.Tasks.TaskManager.Service.UserRepoService;

@Configuration
@EnableWebSecurity
public class AuthConfiguration {
	
	@Autowired
	public UserRepoService user;
	
	@Autowired 
	private AppFilter app;
	
	@Bean
	public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception{
		
		return http.csrf().disable().authorizeHttpRequests().requestMatchers("/user/**","/swagger-ui/**", "/v3/api-docs/**").permitAll().anyRequest().authenticated()
		.and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
		.and().addFilterBefore(app, UsernamePasswordAuthenticationFilter.class).build();
		
		
	}
	
	@Bean
	public AuthenticationManager auth(AuthenticationConfiguration authConfig) throws Exception{
		return authConfig.getAuthenticationManager();
		
	}
	
	@Bean
	public AuthenticationProvider provide() throws Exception{
		DaoAuthenticationProvider  dao = new DaoAuthenticationProvider();
		dao.setPasswordEncoder(encode());
		dao.setUserDetailsService(user);
		return dao;
	}
	
	@Bean
	public PasswordEncoder encode() {
		return new BCryptPasswordEncoder();
	}

}
