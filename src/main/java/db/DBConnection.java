package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() {
		Connection conn = null;

		String url = "jdbc:mysql://localhost:3306/studentmanagementsystem";
		String dbuser = "root";
		String dbpass = "";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(url, dbuser, dbpass);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
}