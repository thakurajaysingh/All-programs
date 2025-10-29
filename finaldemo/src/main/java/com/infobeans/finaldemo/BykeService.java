package com.infobeans.finaldemo;

import org.springframework.stereotype.Component;

@Component("byke")
public class BykeService implements VhicleService{

	@Override
	public void service() {
		// TODO Auto-generated method stub
		
		System.out.println("service for byke is going on");
	}

}
