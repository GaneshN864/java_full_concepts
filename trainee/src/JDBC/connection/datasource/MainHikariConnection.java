package JDBC.connection.datasource;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.sql.DataSource;

public class MainHikariConnection {
	public static void main(String[] args) {
		try {
			for (int i = 0; i <= 9; i++) {
				Connection connection = DataSourceHikariCP.getDataSource().getConnection();
				System.out.println(connection);
			}
//			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
		try {
			InitialContext context=new InitialContext();
			DataSource ds=(DataSource)context.lookup("Hikari");
			Connection c=ds.getConnection();
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
