package conn.example;

import java.io.IOException;
import java.net.URLDecoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/welcomeServlet")
public class welcomeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String user = request.getParameter("user");
		response.setContentType("text/html; charset=UTF-8");
		response.getWriter().println("<p>Welcome" + (user==null?"Guest":escapeHtml(URLDecoder.decode(user,"UTF-8")))+"</p>");
		
	}

	private String escapeHtml(String s) {
		if (s==null) return "";
		return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}



}
