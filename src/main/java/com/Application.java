package com;

import java.lang.foreign.AddressLayout;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.config.Config;
import com.model.Address;
import com.model.User;

public class Application {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
		
		User user = context.getBean("user",User.class);
//		User user = context.getBean(User.class);
		System.out.println(user);
		System.out.println(user.hashCode());
		System.out.println("------------");
		SimTest simTest = context.getBean("sim",SimTest.class);
		simTest.test();
		SimTest simTe = context.getBean("sim",SimTest.class);
		System.out.println(simTest.hashCode());
		System.out.println(simTe.hashCode());
		
		System.out.println("-------------");
		
		simTest2 simTest2 = context.getBean("simTest2",simTest2.class);
		simTest2.test();
	}
}
