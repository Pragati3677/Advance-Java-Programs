package com.example.servletdemo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class helloServlet extends HttpServlet {
    
    // doGet() method runs when we open the servlet in a browser
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set response type
        response.setContentType("text/html");
        
        // To write output to browser
        PrintWriter out = response.getWriter();
        
        // Output HTML content
        out.println("<html>");
        out.println("<head><title>Servlet Experiment 1</title></head>");
        out.println("<body style='background-color:#f2f2f2; font-family:Arial;'>");
        out.println("<h2 style='color:green;'>Welcome Pragati!</h2>");
        out.println("<p>This is your first Servlet program 😊</p>");
        out.println("<hr>");
        out.println("<p>Servlet executed successfully on Tomcat Server.</p>");
        out.println("</body>");
        out.println("</html>");
        
        out.close();
    }
}
