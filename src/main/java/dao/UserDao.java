package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
	public static boolean validateUser(String userName , String userPassword) {
		String query = "select * from emp where name = ?  and password = ?";
		PreparedStatement statement;
	
		try {
			statement = DBConnection.getMyConnection().prepareStatement(query);
			statement.setString(1, userName);
			statement.setString(2, userPassword);
			
			ResultSet executeQuery = statement.executeQuery();
			if(executeQuery.next()) {
				System.out.println("done");
				return true;
			}
			else {
				return false;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
