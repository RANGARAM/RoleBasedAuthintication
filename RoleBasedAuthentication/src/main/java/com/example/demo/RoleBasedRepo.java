package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleBasedRepo extends JpaRepository<User, Integer> {
	public User findByName(String name);
}
