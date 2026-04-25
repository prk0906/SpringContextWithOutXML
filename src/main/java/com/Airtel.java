package com;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.model.Sim;

@Component("Airtel")
@Primary
public class Airtel implements Sim{

	@Override
	public void call() {
		System.out.println("Calling from Airtel");
	}

}
