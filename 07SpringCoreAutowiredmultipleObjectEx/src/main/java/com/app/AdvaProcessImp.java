package com.app;

import org.springframework.stereotype.Component;

@Component
public class AdvaProcessImp implements Process {

	@Override
	public void type() {
		System.out.println("Advance Process Class");
		
	}

	@Override
	public String toString() {
		return "AdvaProcessImp []";
	}

}
