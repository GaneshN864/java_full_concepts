package JDBC.connection.datasource;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataSourceHikariCP {
	
	private static HikariDataSource dataSource;
	
	static {
		HikariConfig config=new HikariConfig();
		
		config.setJdbcUrl("jdbc:postgresql://localhost:5432/training_db");
		config.setUsername("postgres");
		config.setPassword("postgres");
		
		//pool configuration
		config.setMinimumIdle(5);				//idle connection is denoted as 5
		config.setMaximumPoolSize(10);			//max Connection is 10 
		config.setConnectionTimeout(20000);		//how long the use to wait for the connection after 10 connection used
		config.setIdleTimeout(600000);			//idle connection is 5 extra connection will kill after the given time 
		config.setMaxLifetime(1800000);			// after the given time the connection are unused then the all the connection will kill or clean up the memory
		
		
		config.setDataSourceJNDI("Hikari");
		//optional but good practices
		config.setPoolName("Hikari_pool");
		dataSource=new HikariDataSource(config);
	}
	
	public static DataSource getDataSource() {
		return dataSource;
	}

}
