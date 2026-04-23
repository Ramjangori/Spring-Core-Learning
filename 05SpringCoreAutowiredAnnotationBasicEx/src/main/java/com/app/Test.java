package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
		
		    Service s = ac.getBean("service" , Service.class);
				System.out.println(s);
		
	}

}
