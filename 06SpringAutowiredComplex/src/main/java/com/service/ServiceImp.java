package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.daoLayer.Dao;

@Component
public class ServiceImp implements Service {
     @Autowired
	 Dao d;

	 @Override public void SendDao() {
		d.save();
		
	 }
	 
    
}
