package JDBC.connection;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class preparedStatement {
	public static void main(String[] args) {
		Connection con=null;
		PreparedStatement pro=null;
		Statement str=null;
		try {
			con=GetConnection.getConnection();
			
			String sql="Select salary,emp_id from employee where emp_id=? and emp_name=?";
			
//			String sqp1="Select * from employee where emp_id=3";
			String sqp1="Select * from employee";
			
//			str=con.createStatement();
//			ResultSet res=str.executeQuery(sqp1);
			pro=con.prepareStatement(sqp1);
//			sqp1+=" or 1=1";
//			pro.setInt(1, 2);
//			pro.setString(2, "Kamal");
			ResultSet res=pro.executeQuery();
			while(res.next()) {
				String name=res.getString("emp_name");
				if(res.wasNull()) {
					System.out.println("null");
				}else
					System.out.println(name);
				
				
				System.out.print(res.getString("salary")+" ");
				System.out.print(res.getInt("emp_id")+" ");
				int id=res.getInt("dept_id");
				if(res.wasNull()) {
					System.out.println("Null");
				}else 
					System.out.println(id);
				
			
				System.out.println();
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			GetConnection.closeStatement(pro);
			GetConnection.closeConnection(con);
		}
	}
}
