package JDBC.connection.task;

import java.sql.Connection;
import java.sql.Statement;

import JDBC.connection.GetConnection;

public class CreatingNewTable {
	public static void main(String[] args) {
		Connection connection=null;
		Statement statement= null;
		try {
			connection =GetConnection.getConnection();
			statement=connection.createStatement();
//			StringBuilder SQLStatement=new StringBuilder();
//			SQLStatement.append("Create Table project(project_id int generated always as identity primary key,");
//			SQLStatement.append("project_name varchar(20) not null);");
//			
//			statement.execute(SQLStatement.toString());
			
//			statement.execute("Alter table employee add column project_id int");
			
//			statement.execute("Alter table employee add constraint fk foreign key (project_id) References project(project_id)");
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}finally {
			GetConnection.closeStatement(statement);
			GetConnection.closeConnection(connection);
		}
	}

}
