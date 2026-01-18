package conn.example;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/startServlet")
public class startServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name  = request.getParameter("name");
		if (name == null)name = "guest";
		String url = response.encodeURL("welcome?user=" + URLEncoder.encode(name, "UTF-8"));
		response.setContentType("text/html");
		response.getWriter().println("<p><a href='" + url + "'>Continue to welcomeServlet</a></p>");

				
	}

}
