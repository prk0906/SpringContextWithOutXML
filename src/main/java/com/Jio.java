package com;

import org.springframework.stereotype.Component;

import com.model.Sim;

import jakarta.annotation.PostConstruct;

@Component
public class Jio implements Sim{

	public Jio() {
		System.out.println("Jio Constructor");
	}
	@Override
	public void call() {
		System.out.println("Calling from Jio");
	}
	
	@PostConstruct
	public void init() {
		System.out.println("init called");
	}

}
