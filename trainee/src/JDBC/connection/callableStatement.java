package JDBC.connection;

import java.io.FileReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Properties;

public class callableStatement {
	public static void main(String[] args) throws Exception {
		FileReader fw = new FileReader("src/JDBC/connection/connection.properties");
		Properties properties = new Properties();
		properties.load(fw);

		Connection connection = DriverManager.getConnection(properties.getProperty("url"),
				properties.getProperty("username"), properties.getProperty("password"));

////		CallableStatement callableStatement=connection.prepareCall("call update_salary_by_department(2)");
//		CallableStatement callableStatement = connection.prepareCall("call update_salary_by_department(?)");
//		callableStatement.setInt(1, 2);
//
//		boolean flag = callableStatement.execute();
//		System.out.println(flag);
//		int a = callableStatement.getUpdateCount();
//		System.out.println(a);
		
		connection.setAutoCommit(false);

		CallableStatement callableStatement = connection.prepareCall("CALL get_employee_by_department(?,?)");

		callableStatement.setInt(1, 4);
		callableStatement.setNull(2, java.sql.Types.REF_CURSOR);
		callableStatement.registerOutParameter(2, java.sql.Types.REF_CURSOR);
		

		boolean flag = callableStatement.execute();
//		System.out.println(flag);
		ResultSet res = (ResultSet)callableStatement.getObject(2);

		while (res.next()) {
			System.out.print(" Name: " + res.getString("emp_name")+" ");
			System.out.print(" id: " + res.getString("emp_id")+" ");
			System.out.print(" dept id: " + res.getString("dept_id")+" ");
			System.out.print(" salary: " + res.getString("salary")+" ");
			System.out.println();

		}

	}
}
