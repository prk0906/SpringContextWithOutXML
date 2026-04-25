package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.model.Sim;

@Component("sim")
@Scope("singleton")
public class SimTest {
	@Autowired
	@Qualifier(value = "jio")
	Sim sim;
	public void test() {
		sim.call();
	}
}
