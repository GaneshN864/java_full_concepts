package JDBC.connection.datasource;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
	public static void main(String[] args) {
		try {
			for(int i=0;i<=5;i++) {
			Connection connection=DataSourcePostgres.getDataSource().getConnection();
			System.out.println(connection);}
//			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
