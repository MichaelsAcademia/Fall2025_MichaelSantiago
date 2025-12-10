package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ApplicantDao {

	public static int saveApplicant(PersonalInfo info) throws SQLException {
		
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet rSet = null;
		
		try {
			connection = DB.getConnection();
			String query = "INSERT INTO applicants (fullname, address, email, phone, highest_education, gender) VALUES (?, ?, ?, ?, ?, ?)";
			statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
			
			statement.setString(1, info.getFullName());
			statement.setString(2,  info.getCurrentAddress());
			statement.setString(3,  info.getEmailAddress());
			statement.setString(4,  info.getContactNumber());
			statement.setString(5,  info.getHighestEducationalAttainment());
			statement.setString(6,  info.getGender());
			
			statement.executeUpdate();
			ResultSet rs = statement.getGeneratedKeys();
			if (rs.next()) {
				return rs.getInt(1);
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
		
		return 0;
	}
	
}
