import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

import db.DBConnection;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
                              throws ServletException, IOException { 
        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {

            String name = req.getParameter("name");
            String address = req.getParameter("address");
            String phone = req.getParameter("phone");
            String email = req.getParameter("email");
            String dob = req.getParameter("dob");

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(name,address,phone,email,dob) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, address);
                ps.setString(3, phone);
                ps.setString(4, email);
                ps.setDate(5, java.sql.Date.valueOf(dob));
                ps.executeUpdate();
            }

            con.close();
            // Redirect to student list
            resp.sendRedirect("studentList.jsp");

        } catch (Exception e) {
            e.printStackTrace(); // log in server
            resp.getWriter().println("<h3>Error occurred: " + e.getMessage() + "</h3>");
        }
    }
}
