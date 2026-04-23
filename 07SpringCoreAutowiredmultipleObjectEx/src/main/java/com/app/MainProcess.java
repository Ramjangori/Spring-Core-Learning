package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("mp")
public class MainProcess {
	@Autowired
	@Qualifier("processImp")
    private Process p;
    
    @Value("3.4")
    private double time;

	@Override
	public String toString() {
		return "MainProcess [p=" + p + ", time=" + time + "]";
	}
    
}
