<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h2>Add New Student</h2>
	<form action="addStudent" method="post">
		Rno: <input type="text" name="rno" required> <br> Name: <input
			type="text" name="name" required> <br> Address: <input
			type="text" name="address" required><br> Phone: <input
			type="text" name="phone" required> <br> Email: <input
			type="email" name="email" required> <br> Date of Birth:
		<input type="date" name="dob" required><br> <input
			type="submit" value="Add Student">
	</form>
</body>
</html>