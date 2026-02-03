package registrationtask;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//endpoint - validate
public class Validation extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	@Override
	public void doPost(HttpServletRequest req , HttpServletResponse res) throws IOException {
		//Validating
		String username = req.getParameter("uname");
		String password = req.getParameter("pass");
		
		//init param
		ServletConfig src = super.getServletConfig();
		String url = src.getInitParameter("url");
		String uname = src.getInitParameter("uname");
		String pass = src.getInitParameter("pass");
		boolean validating = false;
		//connection 
	    try {
			Connection con = DbConnect.connect(url, uname, pass);
			String query = "select * from student where username = ? and password = ?;";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, username);
			pst.setString(2, password);
			ResultSet rst = pst.executeQuery();
			
			while(rst.next()) { // credential crctna loop ulla pogum
				validating = true;// person register pannirukaaru
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	    
	    //redirect server browser ku order poduthu so browser home.hml reuqest rise panni response get pannudhu
	    if(validating) {
	    	res.sendRedirect("home.html");
	    }else {
	    	res.sendRedirect("invalid-credential.html");
	    }
		
		
	
}
}
