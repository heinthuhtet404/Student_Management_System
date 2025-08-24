import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import db.DBConnection;

import java.sql.*;

@WebServlet("/studentUpdate")
public class UpdateStudentServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
                       throws ServletException, IOException 
{ 
   HttpSession ses = req.getSession(); 
         
   int rno = (int) ses.getAttribute("RNO"); 
 
        Connection con = null; 
     PreparedStatement ps = null; 
                   
    String name = req.getParameter("Name"); 
    String addr = req.getParameter("Addr"); 
    String ph = req.getParameter("Ph"); 
    String email = req.getParameter("Email"); 
    String dob = req.getParameter("Dob"); 
 
 try {         
        con  = DBConnection.getConnection(); 
 
 String sql = "UPDATE students SET name=?, address=?, phone=?, email=?, dob=? WHERE rollno=?"; 
              
   ps = con.prepareStatement(sql); 
 
   ps.setString(1, name); 
         ps.setString(2, addr); 
         ps.setString(3, ph); 
         ps.setString(4, email); 
         ps.setDate(5, java.sql.Date.valueOf(dob)); 
         ps.setInt(6, rno); 
         ps.executeUpdate(); 
    int i =  ps.executeUpdate();           
      if(i == 1) 
  {   
     resp.sendRedirect("studentList.jsp?msg=Update%20Successful"); 
      }             
    }catch(Exception e) 
    { 
       e.printStackTrace();         
    } 
     finally { 
     // Close resources properly 
  try { if (ps != null) ps.close(); } catch (Exception e) {} 
  try { if (con != null) con.close(); } catch (Exception e) 
{} 
  }       
    }
}