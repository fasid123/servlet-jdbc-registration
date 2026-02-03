package registrationtask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Utility Class - always static methods or variables or both present
public class DbConnect  {
	//dbconn
	static {
		//manually mysql driver load panrom
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			//just oru log driver class load aagiruchanu check panna
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public static Connection connect(String url,String uname,String pass) throws SQLException {
		
		//connection obejct return aagum
		return DriverManager.getConnection(url,uname,pass);
		
	}
}
