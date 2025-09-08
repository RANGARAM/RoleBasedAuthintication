package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleBasedController {
	RoleBasedService service;
	
	
	
	public RoleBasedController(RoleBasedService service) {
		super();
		this.service = service;
	}



	@PostMapping("/getData")
	public String getUser(@RequestBody UserRequest req) {
		String name = req.name;
		String password = req.password;
		User ref = service.getData(name);
		if(ref != null) {
			if(ref.name.equals(name) && ref.password.equals(password)) {
				if(ref.getRole() == User.Role.admin) {
					return "Your are Admin";
				} else {
					return "Your are User";
				}
			}
		}
		return "Invalid Credential";
	} 
}
