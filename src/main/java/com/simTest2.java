package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.model.Sim;

@Component
public class simTest2 {
	
	@Autowired
	Sim sim;
	
	@Autowired
	@Qualifier("jio")
	Sim sim2;
	
	public void test() {
		sim.call();
		sim2.call();
	}
}
