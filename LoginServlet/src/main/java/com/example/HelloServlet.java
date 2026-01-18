package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public HelloServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set the content type to HTML
        response.setContentType("text/html");

        // Get the writer to send HTML response
        PrintWriter out = response.getWriter();

        // Write HTML code with new colors
        out.println("<html>");
        out.println("<head><title>My First Servlet</title></head>");
        out.println("<body style='font-family:Verdana; text-align:center; background-color:#E6E6FA;'>");
        out.println("<h1 style='color:#4169E1;'>Welcome to My First Servlet!</h1>");
        out.println("<p style='font-size:18px; color:#4B0082;'>This is my first AJP code running on Tomcat.</p>");
        out.println("<hr style='width:60%; border:1px solid #8A2BE2;'>");
        out.println("<p style='color:#00008B;'>Context Path: " + request.getContextPath() + "</p>");
        out.println("</body>");
        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
