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
		String university = request.getParameter("university");
		
		HttpSession session = request.getSession();
		session.setAttribute("degree", degree);
		session.setAttribute("university",university);
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		out.println("<h2>Final User Information</h2>");
		out.println("Name:" + session.getAttribute("name") +"<br>");
		out.println("Age: " + session.getAttribute("age") +"<br>");
		out.println("Email: " + session.getAttribute("email")+"<br>");
		out.println("Phone: " + session.getAttribute("phone") +"<br>");
		out.println("Degree: " + session.getAttribute("degree") +"<br>");
		out.println("Univernsity: " + session.getAttribute("university") +"<br>");
		out.println("<br><a href='person.html'>Start Again</a>");
	}

}
