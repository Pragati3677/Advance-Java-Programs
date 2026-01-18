package conn.example;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EducationServlet")
public class EducationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public EducationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String degree = request.getParameter("degree");
		String university = request.getParameter("degree");
		
		HttpSession session = request.getSession();
		session.setAttribute("degree", degree);
		session.setAttribute("university", university);
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		out.println("<h2>All information of user</h2>");
		out.println("name"+session.getAttribute("name")+"<br>");
		out.println("age"+session.getAttribute("age")+"<br>");
		out.println("phone"+session.getAttribute("phone")+"<br>");
		out.println("email"+session.getAttribute("email")+"<br>");
		out.println("degree"+session.getAttribute("degree")+"<br>");
		out.println("university"+session.getAttribute("university")+"<br>");
		out.println("<br><a href = 'person.html'> Start Again</a>");
	}

}
