package com.gori;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
 public static void main(String[] args) {
	    AnnotationConfigApplicationContext ac = new AnnotationConfigApplicationContext(MyConfiguration.class);
	    Object  s =  ac.getBean("repo");
	    System.out.println(s);
}
}
