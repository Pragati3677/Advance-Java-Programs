package conn.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class hello extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request,
			HttpServletResponse response)throws ServletException,IOException{
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("uname");
		String email = request.getParameter("uemail");
		
		out.println("<html><body>");
		out.println("<h2>Http request handle successfully</h2>");
		out.println("<b>name:</b>"+name+"<br><br>");
		out.println("<b>email:</b>"+email);
		out.println("</body></html>");
				
	}
}
