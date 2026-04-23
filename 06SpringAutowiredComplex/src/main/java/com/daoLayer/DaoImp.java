package com.daoLayer;

import org.springframework.stereotype.Component;

@Component
public class DaoImp implements Dao {

	@Override
	public void save() {
		  System.out.println("Data Saved in Database");
		
	}

}
