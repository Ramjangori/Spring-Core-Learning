package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
  public static void main(String[] args) {
	 AnnotationConfigApplicationContext ac =  new AnnotationConfigApplicationContext(Config.class);
	 
	   Object o = ac.getBean("mp");
	   System.out.println(o);
}
}
