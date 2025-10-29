package com.infobeans.qualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Consumer {

	
	
	private VhicleService vhicleservice;

	public VhicleService getVhicleservice() {
		return vhicleservice;
	}

	public void setVhicleservice(VhicleService vhicleservice) {
		this.vhicleservice = vhicleservice;
	}
	
	@Autowired
		public Consumer(@Qualifier("car") VhicleService vhicleservice) {
		super();
		this.vhicleservice = vhicleservice;
	}

	public void doService()
	{
		vhicleservice.service();
	}
	
	
}
