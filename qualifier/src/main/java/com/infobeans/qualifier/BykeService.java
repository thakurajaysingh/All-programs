package com.infobeans.qualifier;

import org.springframework.stereotype.Component;

@Component("byke")
public class BykeService implements VhicleService {

	@Override
	public void service() {
		// TODO Auto-generated method stub
		
		System.out.println("byke service is going on");
	}

}
