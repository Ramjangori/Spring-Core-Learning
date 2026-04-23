package com.app;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Repository {
	 @Value("Repository Object")
	private String entity;

	 @Override
	 public String toString() {
		return "Repository [entity=" + entity + "]";
	 }
	
	 
	

}
