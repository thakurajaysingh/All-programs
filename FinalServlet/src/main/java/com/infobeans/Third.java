package com.infobeans;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Third
 */
@WebServlet("/service")
public class Third extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
System.out.println("service is called");
response.setContentType("text/html");
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		PrintWriter pw=response.getWriter();
	
		
		if(password.equals("abc"))
		{
			RequestDispatcher rd=request.getRequestDispatcher("success");
			rd.forward(request, response);
		}
		else
		{
			pw.print("Incorrect password");
			RequestDispatcher rd=request.getRequestDispatcher("index.html");
			rd.include(request, response);
		}
	}

	

}
