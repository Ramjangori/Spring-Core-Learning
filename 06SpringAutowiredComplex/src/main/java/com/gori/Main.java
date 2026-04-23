package com.gori;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.controller.Controller;

@Component("m")
public class Main {
@Autowired
   Controller c ;

@Override
public String toString() {
	return "Main [c=" + c + "]";
}


}