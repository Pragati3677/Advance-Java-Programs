package conn.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/handle")
public class handle extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public handle() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("name");
		String email = request.getParameter("Email");
		
		out.println("<html><body>");
		out.println("name is"+name+"<br><br>");
		out.println("Email is"+email+"<br><br>");
		out.println("</html></body");
		
		
	}

}
