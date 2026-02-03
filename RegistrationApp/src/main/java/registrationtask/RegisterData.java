package registrationtask;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//endpoint - register
public class RegisterData extends HttpServlet{

	
	private static final long serialVersionUID = 1L;

	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
		//url data fetch panrom
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String mobile = req.getParameter("mobile");
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		//init param
		ServletConfig src = super.getServletConfig();
		String url = src.getInitParameter("url");
		String uname = src.getInitParameter("uname");
		String pass = src.getInitParameter("pass");
		try {
			
			//Jdbc connection  create panrom bcse value add panna porom databasela
			Connection con = DbConnect.connect(url, uname, pass);
			String query = "insert into student values(?,?,?,?,?)";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, name);
			pst.setString(2, email);
			pst.setString(3, mobile);
			pst.setString(4, username);
			pst.setString(5, password);
			
			//console log 
			int rows = pst.executeUpdate();
			System.out.println("Rows Affected "+rows);
			
			pst.close();//once operation mudinjathum close pannidanum
			con.close();//once operation mudinjathum close pannidanum
			
			// redirection panradhu server adhunaala response object venum
			res.sendRedirect("reg-success.html"); 
			//server route kaatudhu browser so response object vachidhan redirect server pannum
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}
