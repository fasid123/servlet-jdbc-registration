package registrationtask;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//show - json format response
//endpoint - show
public class ShowData extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		//init - param
		ServletConfig src = super.getServletConfig();
		String url = src.getInitParameter("url");
		String uname = src.getInitParameter("uname");
		String pass = src.getInitParameter("pass");
		StringBuilder sb = new StringBuilder();
		boolean comma = true;
			try {
				//connection
				Connection con = DbConnect.connect(url, uname, pass);
				String query = "select * from student";
				PreparedStatement pst = con.prepareStatement(query);
				ResultSet rst = pst.executeQuery();
				
				sb.append("[");
				while(rst.next()) {
					
					if (!comma) {
						sb.append(","); //comma logic kaaga
					}
					sb.append("  {");
					sb.append("\"name\":"+"\""+rst.getString("name")+"\",");
					sb.append("\"email\":"+"\""+rst.getString("email")+"\",");
					sb.append("\"mobile\":"+"\""+rst.getString("mobile")+"\",");
					sb.append("\"username\":"+"\""+rst.getString("username")+"\",");
					sb.append("\"password\":"+"\""+rst.getString("password")+"\"");
					sb.append("  }");
					
					comma = false; //comma logic kaaga
				}
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
			sb.append("]");
			
			//browserku response json formatla display panna
			String json = sb.toString();
			res.setContentType("application/json");
			PrintWriter out = res.getWriter();
			out.println(json);
	
}
}
