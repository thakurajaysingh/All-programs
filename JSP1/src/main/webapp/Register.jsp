<html>
	

<head>
	</head>
	
	<body>
		
		<h1>Welcome in our World</h1>
		
		<%
		
		  String id=request.getParameter("id");
		  String name=request.getParameter("name");
		  String salary=request.getParameter("salary");
		  int id1=Integer.parseInt(id);
		%>
		
		<h1 style="color:red">ID IS:<%=id1%></h1>
		Name is <%= name%>
		Salary is <%=salary%>
		</body>
</html>