package com.ramjan;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("aa")
public class Hendler {
	@Value("Ramjan")
	private  String name;
	@Value("Java Full Stack")
	 private String Course;
	public Hendler() {
		super();
		
	}
	@Override
	public String toString() {
		return "Hendler [name=" + name + ", Course=" + Course + "]";
	}
	
	

	
}
