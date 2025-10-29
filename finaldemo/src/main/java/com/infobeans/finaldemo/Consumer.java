package com.infobeans.finaldemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Consumer {

	
	@Autowired
	@Qualifier("byke")
	private VhicleService vhicleservice;

	public VhicleService getVhicleservice() {
		return vhicleservice;
	}

	public void setVhicleservice(VhicleService vhicleservice) {
		this.vhicleservice = vhicleservice;
	}

	public Consumer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Consumer(VhicleService vhicleservice) {
		super();
		this.vhicleservice = vhicleservice;
	}
	
	
	public void doService()
	{
		vhicleservice.service();
	}
}
