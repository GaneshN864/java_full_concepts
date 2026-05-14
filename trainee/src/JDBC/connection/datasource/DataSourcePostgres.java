package JDBC.connection.datasource;

import javax.sql.DataSource;

import org.postgresql.ds.PGPoolingDataSource;

public class DataSourcePostgres {

	private static PGPoolingDataSource dataSource;
	static {
		dataSource = new PGPoolingDataSource();

		dataSource.setServerNames(new String[] { "localhost" });
		dataSource.setPortNumbers(new int[] { 5432 });
		dataSource.setDatabaseName("training_db");
		dataSource.setUser("postgres");
		dataSource.setPassword("postgres");

		dataSource.setMaxConnections(4);
		dataSource.setInitialConnections(5);

	}

	public static DataSource getDataSource() {
		return dataSource;
	}

}
