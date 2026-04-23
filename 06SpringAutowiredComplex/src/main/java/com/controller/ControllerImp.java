package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.service.Service;



@Component
public class ControllerImp implements Controller {
	
	 @Autowired
	 Service s;
	 

	@Override
	public String toString() {
		return "ControllerImp []";
	}

	@Override
	public void getinfo() {
		System.out.println("data fetch from Service");
		
	}

	@Override
	public void sendToservice() {
		s.SendDao();
		System.out.print("Data send to service Layer");
	}

}
