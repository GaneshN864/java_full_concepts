package JDBC.connection;

import java.sql.Statement;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Properties;

public class CursorMovement {

	public static void main(String[] args) throws Exception {
		FileReader fw = new FileReader("src/JDBC/connection/connection.properties");
		Properties properties = new Properties();
		properties.load(fw);

		Connection connection = DriverManager.getConnection(properties.getProperty("url"),
				properties.getProperty("username"), properties.getProperty("password"));
		Statement statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
		connection.setAutoCommit(false);
		ResultSet resultSet=statement.executeQuery("Select * from employee");
		
		while(resultSet.next()) {
			String name=resultSet.getString("emp_name");
			double salary=resultSet.getDouble("Salary");
			System.out.println(name+" "+salary);
		}
		
		while(resultSet.previous()) {
			String name=resultSet.getString("emp_name");
			double salary=resultSet.getDouble("Salary");
			System.out.println(name+" "+salary);
		}
		System.out.println();
		
	
		
		resultSet.absolute(5);
		String name=resultSet.getString("emp_name");
		double salary=resultSet.getDouble("Salary");
		System.out.println(name+" "+salary);
		
		resultSet.next();
		String name1=resultSet.getString("emp_name");
		double salary2=resultSet.getDouble("Salary");
		System.out.println(name1+" "+salary2);
		
		/*
		 * resultSet.insertRow(); resultSet.updateString(1, "Mugesh");
		 * resultSet.updateRow();
		 */
		
	}

}
