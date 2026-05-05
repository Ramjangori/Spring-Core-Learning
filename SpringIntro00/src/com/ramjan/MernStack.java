package com.ramjan;

public class MernStack implements Course {

	@Override
	public boolean getCourse(double amount) {
		 System.out.println("You have Enrolled in MernStack Course ...");
		 System.out.println("Course Price...: Rs " + amount);
		return true;
	}

}
