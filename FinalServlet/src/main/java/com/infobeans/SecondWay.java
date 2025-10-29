package com.infobeans;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/about")
public class SecondWay  extends GenericServlet{

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
System.out.println("service is called");
		
		
		String name=request.getParameter("name");
		PrintWriter pw=response.getWriter();
		pw.print("welcome in our second servlet "+name);
	}

}
