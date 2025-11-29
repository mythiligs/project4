package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Dbconnect {
	public static Connection conn=null;
	public static Connection getConnection() throws Exception
	{
		if(conn==null)
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mphasis","root","root@39");
		}
		return conn;
	}
}
