package JDBC.connection;

import static JDBC.connection.GetConnection.closeConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TakeConnection {
	public static void main(String[] args) {
		Connection connection = null;
		Statement statement=null;
		
		try {
			
			
			List<Employee> employee = new ArrayList();
			connection = GetConnection.getConnection();
			connection.setAutoCommit(false);
			statement = connection.createStatement();
			ResultSet result = statement.executeQuery("Select emp_name,emp_id,salary,dept_id from employee");
			while (result.next()) {
//				System.out.println("id: " + result.getInt("emp_id") + " Name: " + result.getString("emp_name")
//						+ "->salary " + result.getDouble("salary"));
				employee.add(new Employee(result.getString("emp_name"), result.getInt("emp_id"),
						result.getDouble("salary"), result.getInt("dept_id")));

			}
			
//			System.out.println(employee.toString());

			employee.stream().forEach(System.out::println);
			
			connection = GetConnection.getConnection();
			connection.setAutoCommit(false);
			statement = connection.createStatement();
			ResultSet result1 = statement.executeQuery("select e1.emp_name,e1.emp_id,e1.dept_id,e2.dept_id from employee e1 join employee e2 on e1.emp_name=e2.emp_name and e1.emp_id != e2.emp_id and e1.emp_id>e2.emp_id");
			while (result1.next()) {
//				System.out.println("id: " + result.getInt("emp_id") + " Name: " + result.getString("emp_name")
//						+ "->salary " + result.getDouble("salary"));
				System.out.println(result1.getInt("dept_id"));
				System.out.println(result1.getInt(4));

			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			GetConnection.closeStatement(statement);
			closeConnection(connection);  // see the import statement it is very important
			
		}
	}

}
