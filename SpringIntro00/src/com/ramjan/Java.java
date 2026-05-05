package com.ramjan;

public class Java implements Course {

	@Override
	public boolean getCourse(double amount) {
		 System.out.println("You have Enrolled in java Course ...");
		 System.out.println("Course Price...: RS " + amount);
		return true;
	}

}
