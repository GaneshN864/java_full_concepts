package JDBC.connection.MetaData;

import java.sql.Connection;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;

import JDBC.connection.GetConnection;

public class ParameterMetaDataMain {
	public static void main(String[] args) throws Exception {
		Connection connection = GetConnection.getConnection();

		PreparedStatement preparedStatement = connection.prepareStatement("Select * from employee where emp_name=?");
//		preparedStatement.setInt(1, 1);
		ParameterMetaData data = preparedStatement.getParameterMetaData();
		int count = data.getParameterCount();

		System.out.println("Parameter count: " + count);

		System.out.println("...............................................................");

		for (int i = 1; i <= count; i++) {
			System.out.println("parameter: " + i + " DB Type: " + data.getParameterTypeName(i) + " JDBC type: "
					+ data.getParameterType(i) + " Null Data: "
					+ (data.isNullable(i) == ParameterMetaData.parameterNullable));
		}
	}

}
