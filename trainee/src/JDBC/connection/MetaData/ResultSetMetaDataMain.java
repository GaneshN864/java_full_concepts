package JDBC.connection.MetaData;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import JDBC.connection.GetConnection;

public class ResultSetMetaDataMain {
	public static void main(String[] args) throws Exception{
		Connection connection=GetConnection.getConnection();
		
		Statement statement = connection.createStatement();
		ResultSet res=statement.executeQuery("select * from employee");
		
		ResultSetMetaData rsmd=res.getMetaData();
		
		int columnCount=rsmd.getColumnCount();
		System.out.println("Column Count: "+columnCount);
		
		System.out.println("Column Details: ");
		for(int i=1;i<=columnCount;i++) {
			System.out.println("Column "+i+": Cloumn name "+rsmd.getColumnName(i)+" column type "+rsmd.getColumnType(i));
		}

		
	}

}
