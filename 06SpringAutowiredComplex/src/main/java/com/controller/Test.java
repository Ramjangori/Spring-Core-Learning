package com.controller;



import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.gori.Config;

public class Test {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac =  new AnnotationConfigApplicationContext(Config.class);
		                Object o =  ac.getBean("m");
		                
		                System.out.println(o);
		
	}
}
