package com.infoobeans;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Servlet implementation class Register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Register() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		  response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        String id = request.getParameter("id");
	        String name = request.getParameter("name");
	        String salaryStr = request.getParameter("salary");
	        String action = request.getParameter("action");
	        
	        
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/servletjdbc?useSSL=false&serverTimezone=UTC",
	                    "root", "root");

	            if (action.equals("Insert")) {
	                PreparedStatement ps = con.prepareStatement("INSERT INTO employee(id,name, salary) VALUES(?,?, ?)");
	               ps.setInt(1, Integer.parseInt(id));
	                ps.setString(2, name);
	                ps.setDouble(3, Double.parseDouble(salaryStr));
	                ps.executeUpdate();
	                out.println("<h3>✅ Inserted successfully!</h3>");
	            } 
	            
	            else if ("Update".equals(action)) {
	                if (id == null || id.isEmpty()) {
	                    out.println("<p style='color:red;'>ID required for update!</p>");
	                } else {
	                    PreparedStatement ps = con.prepareStatement("UPDATE employee SET name=?, salary=? WHERE id=?");
	                    ps.setString(1, name);
	                    ps.setDouble(2, Double.parseDouble(salaryStr));
	                    ps.setInt(3, Integer.parseInt(id));
	                    int rows = ps.executeUpdate();
	                    if(rows>0) out.println("<h3>✅ Updated successfully!</h3>");
	                    else out.println("<p style='color:red;'>No record found with this ID</p>");
	                }
	            } 
	            
	            else if ("Delete".equals(action)) {
	                if (id == null || id.isEmpty()) {
	                    out.println("<p style='color:red;'>ID required for delete!</p>");
	                } else {
	                    PreparedStatement ps = con.prepareStatement("DELETE FROM employee WHERE id=?");
	                    ps.setInt(1, Integer.parseInt(id));
	                    int rows = ps.executeUpdate();
	                    if(rows>0) out.println("<h3>✅ Deleted successfully!</h3>");
	                    else out.println("<p style='color:red;'>No record found with this ID</p>");
	                }
	            }
	            
	            // Display all records
	            out.print("<h3>All Employees:</h3>");
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery("SELECT * FROM employee");
	            out.print("<table border='1' cellpadding='5'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
	            while (rs.next()) {
	                out.print("<tr><td>" + rs.getInt("id") + "</td><td>" + rs.getString("name") + "</td><td>" + rs.getDouble("salary") + "</td></tr>");
	            }
	            out.print("</table>");
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace(out);
	        }
	        
	        
	        
	}

}
