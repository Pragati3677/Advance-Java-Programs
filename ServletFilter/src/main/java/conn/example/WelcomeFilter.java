package conn.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/WelcomeFilter")
public class WelcomeFilter extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String name = request.getParameter("name");
		 
		if(name == null || name.trim().isEmpty()) {
			name = "Guest";
		}
		out.println("<h3> welcome, "+ name + "!</h3>");
		out.println("<p>you have successfully passed through the filter</p>");
		

	}


}
