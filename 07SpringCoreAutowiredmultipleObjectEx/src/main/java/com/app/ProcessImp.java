package com.app;

import org.springframework.stereotype.Component;

@Component
public class ProcessImp  implements Process{

	@Override
	public void type() {
		System.out.println("Process Impl Class");
		
	}

	@Override
	public String toString() {
		return "ProcessImp []";
	}

}
