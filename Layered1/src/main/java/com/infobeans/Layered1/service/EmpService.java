package com.infobeans.Layered1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.infobeans.Layered1.dao.EmpDao;

@Component
public class EmpService {

	@Autowired
	private EmpDao empdao;
	
	public void saveUser()
	{
		System.out.println("service is called");
		empdao.store();
	}
}
