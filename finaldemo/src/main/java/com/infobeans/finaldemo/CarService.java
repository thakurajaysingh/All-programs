package com.infobeans.finaldemo;

import org.springframework.stereotype.Component;

@Component("car")
public class CarService implements VhicleService{

	@Override
	public void service() {
		// TODO Auto-generated method stub
		
		System.out.println("car service is going on");
	}

}

