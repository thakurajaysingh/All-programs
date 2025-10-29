package com.infobeans.Layered1.dao;

import org.springframework.stereotype.Component;

@Component
public class EmpDao {

	
	   public void store()
	   {
		   
		   System.out.println("dao is called");
		   System.out.println("Employee data saved in dadabase");
	   }
}
