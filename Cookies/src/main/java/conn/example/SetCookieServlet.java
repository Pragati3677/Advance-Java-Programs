package conn.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SetCookieServlet")
public class SetCookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String username = request.getParameter("username");
		if(username == null) username = "Guest";
		
		Cookie userCookie = new Cookie("username", URLEncoder.encode(username,"UTF-8"));
		userCookie.setMaxAge(60*60*24);
		userCookie.setPath("/");
		userCookie.setHttpOnly(true);
		response.addCookie(userCookie);

		
		response.setContentType("text/html ; charset = UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<p> cookie set for user:" +username+ "</p>");
		out.println("<p><a href='index.html'> Back </a> | <a href = 'ReadCookiesServlet'> Read cookie </a></p>");
		
	}

}
