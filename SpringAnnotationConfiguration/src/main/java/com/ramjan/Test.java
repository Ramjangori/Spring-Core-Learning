package com.ramjan;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Test {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ac = new  AnnotationConfigApplicationContext();
		ac.scan("com.ramjan");
		ac.refresh();
		Object o = ac.getBean("aa");
		System.out.println(o);
	}

}
