import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import db.DBConnection;

import java.sql.*;

@WebServlet("/delStudent")
public class DeleteStudentServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		int RNO = Integer.parseInt(req.getParameter("rno"));

		Connection conn;
		PreparedStatement ps;
		ResultSet rs;

		try {
			conn = DBConnection.getConnection();

			String sql = "DELETE FROM students WHERE rollno=?";

			ps = conn.prepareStatement(sql);
			ps.setInt(1, RNO);

			int i = ps.executeUpdate();
			if (i > 0) {
				res.sendRedirect("studentList.jsp?msg=Student+Deleted+Successfully");
			} else {
				res.sendRedirect("studentList.jsp?msg=Delete%20Failed");
			}
		} catch (Exception e) {
			e.printStackTrace();

			res.sendRedirect("studentList.jsp?msg=Error%20While%20Deleting");
		}
	}
}