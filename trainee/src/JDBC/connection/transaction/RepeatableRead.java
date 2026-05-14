package JDBC.connection.transaction;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

import JDBC.connection.GetConnection;

public class RepeatableRead {
	public static void main(String[] args) throws Exception{
		Connection connection =GetConnection.getConnection();
		
		connection.setAutoCommit(false);
		connection.setTransactionIsolation(connection.TRANSACTION_REPEATABLE_READ);
		Statement statement = connection.createStatement();
		
		ResultSet res= statement.executeQuery("Select * from employee where emp_id=2");
		
		while (res.next()) {
			System.out.println(res.getDouble("salary"));
		}
		
		Thread.sleep(10000);
		
		ResultSet res1= statement.executeQuery("Select * from employee where emp_id=3");
		
		while (res1.next()) {
			System.out.println(res1.getDouble("salary"));
		}
	}

}
