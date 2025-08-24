import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import db.DBConnection;

import java.sql.*;

@WebServlet("/loadStudent")
public class LoadStudentServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int RNO = Integer.parseInt(req.getParameter("rno"));

		HttpSession session = req.getSession();

		Connection conn;
		PreparedStatement ps;
		ResultSet rs;
		RequestDispatcher rd;

		PrintWriter out;
		out = resp.getWriter();

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT * FROM students WHERE rollno = ?";
			ps = conn.prepareStatement(sql);

			ps.setInt(1, RNO);

			rs = ps.executeQuery();

			if (rs.next()) {

				// store ID in session
				session.setAttribute("RNO", rs.getInt("rollno"));

				req.setAttribute("students", rs);

				rd = req.getRequestDispatcher("update_form.jsp");
				rd.forward(req, resp);
			} else {
				out.println("Student not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}