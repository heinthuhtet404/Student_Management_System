<%@ page import="java.sql.*"%>
<%@page import="db.DBConnection"%>
<html>
<head>
<title>Student List</title>
</head>
<body>
	<h2>Student List</h2>
	<a href="add_student.jsp">Add New Student</a>
	<br>
	<br>
	<table border="1" cellpadding="10">
		<tr>
			<th>Roll No</th>
			<th>Name</th>
			<th>Address</th>
			<th>Phone</th>
			<th>Email</th>
			<th>Date of Birth</th>
			<th>Actions</th>
		</tr>
		<%
		Connection con;
		PreparedStatement ps;
		try {
			con = DBConnection.getConnection();

			String sql = "SELECT * FROM students";
			ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt("rollno")%></td>
			<td><%=rs.getString("name")%></td>
			<td><%=rs.getString("address")%></td>
			<td><%=rs.getString("phone")%></td>
			<td><%=rs.getString("email")%></td>
			<td><%=rs.getDate("dob")%></td>
			<td>
				<form action="loadStudent" method="get" style="display: inline;">
					<input type="hidden" name="rno" value="<%=rs.getInt("rollno")%>">
					<input type="submit" value="Edit">
				</form>

				<form action="delStudent" method="post" style="display: inline;">
					<input type="hidden" name="rno" value="<%=rs.getInt("rollno")%>">
					<input type="submit" value="Delete"
						onclick="return confirm('Are you  sure to delete?')">
				</form>
			</td>

		</tr>
		<%
		}
		con.close();
		} catch (Exception e) {
		e.printStackTrace();
		}
		%>
	</table>
</body>
</html>
