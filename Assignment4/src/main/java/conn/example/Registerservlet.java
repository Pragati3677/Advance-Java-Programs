package conn.example;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Registerservlet")
public class Registerservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Load MySQL Driver for Connector 5.1.42
            Class.forName("com.mysql.jdbc.Driver");

            // Database connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ajtdb?useSSL=false", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(name, email, password) VALUES (?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h3>Registration Successful!</h3>");
            } else {
                out.println("<h3>Registration Failed!</h3>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }

    // Optional - handles GET requests gracefully
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h3>Please submit the form instead of accessing this URL directly.</h3>");
    }
}