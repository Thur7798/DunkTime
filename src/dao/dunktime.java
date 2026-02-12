package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class dunktime {
	public Connection getConnection() {
		try {
			return (Connection)DriverManager.getConnection("jdbc:mysql://localhost/dunktime?useSSL=false", "root", "");
		}catch(SQLException e){
			e.printStackTrace();
			
		}
		return null;
	}

}
