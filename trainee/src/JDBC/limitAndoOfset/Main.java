package JDBC.limitAndoOfset;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import JDBC.connection.GetConnection;

public class Main {
	public static void main(String[] args) {
		try {
			int content = 5;
			Connection connection = GetConnection.getConnection();
			Statement statement = connection.createStatement();
			String str = "Select count(*) as count from employee";
			int count = 0;

			ResultSet res = statement.executeQuery(str);
			if (res.next()) {
				count = res.getInt("count");
				System.out.println(count);
			}
			int numberOfPages = (count / content);
			if (count % content != 0) {
				numberOfPages++;
			}
			String str1 = "Select * from employee order by emp_id limit ? offset ?";
			PreparedStatement preparedStatement = connection.prepareStatement(str1);
			int a = 0;
			for (int i = 1; i <= numberOfPages; i++) {
				preparedStatement.setInt(1, content);
				preparedStatement.setInt(2, a);
				a += content;
				ResultSet resultSet = preparedStatement.executeQuery();
				System.out.println("...................Page" + i + "..................");
				while (resultSet.next()) {
					System.out.println("Name :" + resultSet.getString("emp_name"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
