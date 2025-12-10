package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmploymentDao {
	
	public static boolean saveEmployment(EmploymentInfo info, int applicantId) throws SQLException {
		
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet rSet = null;
		
		try {
			connection = DB.getConnection();
			String query = "INSERT INTO employments (applicant_id, date_available, position, salary, legally_authorized, relatives_working, relatives_explain) VALUES (?, ?, ?, ?, ?, ?, ?)";
			statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
			
			statement.setInt(1, applicantId);
			statement.setDate(2,  info.getDatePicker());
			statement.setString(3,  info.getPositionField());
			statement.setFloat(4,  info.getSalaryField());
			statement.setBoolean(5,  info.getAuthGroup());
			statement.setBoolean(6,  info.getRelativesGroup());
			statement.setString(7,  info.getExplainField());
			
			statement.executeUpdate();
			ResultSet rs = statement.getGeneratedKeys();
			if (rs.next()) {
				return rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			
			connection.rollback();
		} finally {
			if (rSet != null) {
				try {
					rSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (statement != null) {
				try {
					statement.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
		return false;
	}
	
}
