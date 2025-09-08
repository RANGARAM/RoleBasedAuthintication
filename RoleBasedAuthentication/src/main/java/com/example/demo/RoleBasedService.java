package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class RoleBasedService {
	RoleBasedRepo repo;
	
	public RoleBasedService(RoleBasedRepo repo) {
		this.repo = repo;
	}
	
	public User getData(String name) {
		return repo.findByName(name);
	}
	
}
