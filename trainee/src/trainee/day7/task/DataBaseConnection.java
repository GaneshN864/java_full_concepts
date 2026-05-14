package trainee.day7.task;

public class DataBaseConnection {
	
	private static DataBaseConnection dbc=null;
	public static DataBaseConnection connection() {
			if(dbc==null) {
				dbc=new DataBaseConnection();
				return dbc;
			}
			else {
				return dbc;
			}
		}
	private DataBaseConnection() {};
	
	public static void getConnection(String url,String userName,String password) {
		DBConfig db=new DBConfig(url,userName,password);
		System.out.println("Url: "+db.getUrl());
		System.out.println("Username :"+db.getUserName());
		System.out.println("Password: "+db.getPassword());
		System.out.println("connected");
	} 
	
	
	
	static class DBConfig{
		private String url,userName,password;
		

		public DBConfig() {
		}

		public DBConfig(String url, String userName, String password) {
			this.url = url;
			this.userName = userName;
			this.password = password;
		}

		public String getUrl() {
			return url;
		}

		public void setUrl(String url) {
			this.url = url;
		}

		public String getUserName() {
			return userName;
		}

		public void setUserName(String userName) {
			this.userName = userName;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}
		
		
	}


}
