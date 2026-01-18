package conn.example;

import java.io.IOException;
import java.time.LocalDateTime;

import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/LoginFilter")
public class LoginFilter extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void init(FilterConfig config) throws ServletException {
        System.out.println("🔹 LoggingFilter initialized");
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Pre-processing
        System.out.println(" Request received at " + LocalDateTime.now());
        String user = request.getParameter("user");
        System.out.println(" User parameter: " + user);

        // Continue request chain
        chain.doFilter(request, response);

        // Post-processing
        System.out.println(" Response sent at " + LocalDateTime.now());
    }

    public void destroy() {
        System.out.println("LoggingFilter destroyed");
    }
}
