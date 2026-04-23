package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Service {
	@Value("Service Name")
	private String name;
	
	@Autowired
	Repository repo;

	@Override
	public String toString() {
		return "Service [name=" + name + ", repo=" + repo + "]";
	}
	
	
	
   
}
