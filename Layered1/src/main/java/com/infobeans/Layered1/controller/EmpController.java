package com.infobeans.Layered1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.infobeans.Layered1.service.EmpService;

@Component
public class EmpController {

	@Autowired
	private EmpService empservice;
	
	
	public void registerUser()
	{
		
		System.out.println("controller called");
		empservice.saveUser();
	}
	
	
	
	
}
