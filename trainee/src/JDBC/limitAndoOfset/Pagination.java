package JDBC.limitAndoOfset;

//import static com.db.jdbc.CreateConnection.closeConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import JDBC.connection.GetConnection;

public class Pagination {
	static final String SQL = """
			SELECT emp_id, emp_name
			FROM employee
			ORDER BY emp_id
			LIMIT ? OFFSET ?
			""";

	public static void main(String[] args) {
		int rowsPerPage = 5;

		try (Connection conn = GetConnection.getConnection()) {
			int totalRows = getTotalPages(conn);
			int numberOfPages = (totalRows % rowsPerPage) + 1;

			// show
			for (int i = 1; i < numberOfPages; i++) {
				showData(conn, i, rowsPerPage);
			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}
	}

	private static int getTotalPages(Connection conn) {
		int totalRows = 0;
		String sql = "select count(*) as COUNT from employee";

		try (Statement stmt = conn.createStatement()) {
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				totalRows = rs.getInt("COUNT");
			}
			System.out.println("TotalRows: " + totalRows);

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return totalRows;
	}

	public static void showData(Connection conn, int pageNumber, int rowsPerPage) throws SQLException {
		int offset = (pageNumber - 1) * rowsPerPage;

		try (PreparedStatement ps = conn.prepareStatement(SQL)) {
			ps.setInt(1, rowsPerPage);
			ps.setInt(2, offset);

			ResultSet rs = ps.executeQuery();
			System.out.println("\n--- Page " + pageNumber + " ---");

			while (rs.next()) {
				System.out.println(rs.getInt("emp_id") + " " + rs.getString("emp_name"));
			}
		}
	}
}
