package com.infobeans.SpringDemo5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class Manager implements Person {

	@Override
	public void hello() {
		// TODO Auto-generated method stub
		
		System.out.println("this is hello from manager");
	}
	
	@Bean
	public Manager getManager()
	{
	return new Manager();
	}

}
