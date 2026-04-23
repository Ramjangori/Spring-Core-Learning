package com.gori;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfiguration {
  @Bean
  public Repository repo() {
	   Repository r = new Repository();
	    r.setEntiry("Ramjan");
	   return r;
  }
}
