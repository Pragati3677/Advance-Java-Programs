package conn.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ReadCookiesServlet")
public class ReadCookiesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html ; charset = UTF-8");
		PrintWriter out = response.getWriter();
		Cookie[] cookies = request.getCookies();
		String user = null;
		if(cookies != null) {
			for(Cookie c : cookies) {
				if("username".equals(c.getName())) {
					user = URLDecoder.decode(c.getValue(),"UTF-8");
				}
			}
		}
		
		if(user != null) {
			out.println("<p> welcome back," + escapHtml(user)+"!</p>");
		}
		else {
			out.println("<p>no username cookie found</p>");
		}
		out.println("<p><a href = 'index.html'>home</a></p>");

	}


	private String escapHtml(String s) {
		if(s==null) return "";
		return s.replace("&","&amp;").replace("<","&lt;").replace(">", "&gt");
	}

}
