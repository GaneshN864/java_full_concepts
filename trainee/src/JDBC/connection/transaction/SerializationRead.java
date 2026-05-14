package JDBC.connection.transaction;

import java.sql.Connection;
import java.sql.ResultSet;
//import java.sql.ResultSetMetaData;
import java.sql.Statement;

import JDBC.connection.GetConnection;

public class SerializationRead {
	public static void main(String[] args) throws Exception {
//		int count=0,count1=0;
		Connection connection = GetConnection.getConnection();

		connection.setAutoCommit(false);
		connection.setTransactionIsolation(connection.TRANSACTION_SERIALIZABLE);
		Statement statement = connection.createStatement();

		ResultSet res = statement.executeQuery("Select * from employee where emp_name='Kamal'");
//		ResultSetMetaData rsmd = res.getMetaData();
//		System.out.println(rsmd.get());

		while (res.next()) {
			System.out.println(res.getDouble("salary"));
//			count++;
		}
//		
//		System.out.println(count);
		Thread.sleep(10000);

		ResultSet res1 = statement.executeQuery("Select * from employee where emp_name='Kamal'");
//		ResultSetMetaData rsmd1 = res1.getMetaData();
//		System.out.println(rsmd1.getColumnCount());

		while (res1.next()) {
			System.out.println(res1.getDouble("salary"));
//			count1++;
		}
//		System.out.println(count1);

	}

}
