package JDBC.connection.MetaData;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

import JDBC.connection.GetConnection;

public class DataBaseMetaDataMain {
	public static void main(String[] args) throws Exception {
		Connection connection=GetConnection.getConnection();
		
		DatabaseMetaData dbmeta=connection.getMetaData();
		
		System.out.println(dbmeta.getDatabaseMajorVersion());
		System.out.println(dbmeta.getDatabaseMinorVersion());
		System.out.println(dbmeta.getDatabaseProductName());
		System.out.println(dbmeta.getDatabaseProductVersion());
		
		System.out.println("........................................................");
		
		ResultSet res=dbmeta.getTables(
				null	      //catalog
				, "public"	 //schema
				, "%"        //table name pattern
				, new String[] {"TABLE"});
		
		while(res.next()) {
			System.out.println("Table: "+res.getString("TABLE_NAME"));
		}

	}

}
