package conn.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SetCookiesServlet")
public class SetCookiesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SetCookiesServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name = request.getParameter("username");
		
		Cookie c = new Cookie("user",name);
		c.setMaxAge(24*60*60);
		response.addCookie(c);
		response.getWriter().println("Cookies are saved");
		

	}

}
