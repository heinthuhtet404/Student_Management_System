<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%@page import="java.sql.*"%>
	<h2>Edit Student Page</h2>
	<%
	ResultSet rs = (ResultSet) request.getAttribute("students");
	%>

	<form action="studentUpdate" method="post">
		Rno: <input type="text" name="id" value="<%=rs.getInt("rollno")%>"
			readonly> <br> Name: <input type="text" name="Name"
			value="<%=rs.getString("name")%>"> <br> Address: <input
			type="text" name="Addr" value="<%=rs.getString("address")%>">
		<br> Phone: <input type="text" name="Ph"
			value="<%=rs.getString("phone")%>"> <br> Email: <input
			type="text" name="Email" value="<%=rs.getString("email")%>">
		<br> Date of Birth: <input type="date" name="Dob"
			value="<%=rs.getString("dob")%>"><br> <input
			type="submit" value="Update Student">
	</form>
</body>
</html>