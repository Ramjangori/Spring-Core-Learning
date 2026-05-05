package com.ramjan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ramjan.entity.Students;
import com.ramjan.repo.StudentRepo;
@Component
public class Test implements CommandLineRunner {
     @Autowired
     private StudentRepo repo;
	@Override
	public void run(String... args) throws Exception {
		System.out.println(repo.getClass().getName());
		Students sob = new Students();
		sob.setSid(1);
		sob.setName("Ramjan");
		sob.setCourse("Java Full Stack");
		sob.setAddress("jaipur");
		
		repo.save(sob);
		
	}

}
