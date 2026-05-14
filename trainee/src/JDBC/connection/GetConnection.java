package JDBC.connection;

import java.sql.Statement;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class GetConnection {
	
	public static Connection getConnection() throws Exception{
		FileReader fr=new FileReader("src/JDBC/connection/connection.properties");
		Properties p=new Properties();
		p.load(fr);
		
		Connection con=DriverManager.getConnection(p.getProperty("url"),p.getProperty("username"),p.getProperty("password"));
		
		return con;
	} 
	
	public static void closeConnection(Connection c) {
		try {
			if(c!=null)
				c.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	public static void closeStatement(Statement c) {
		try {
			if(c!=null)
				c.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
}
