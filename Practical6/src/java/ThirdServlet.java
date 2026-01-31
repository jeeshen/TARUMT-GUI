import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

public class ThirdServlet extends HttpServlet {
    
    // Override the doGet method to handle the GET request from the HTML form
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type
        response.setContentType("text/html");
        
        // Get the PrintWriter
        PrintWriter out = response.getWriter();
        String name = "";
        // Get parameters from the form
        Cookie[] userCookie = request.getCookies();
        if (userCookie != null) {
            for (Cookie cookie:userCookie) {
                if (cookie.getName().equals("username")) {
                    name = cookie.getValue();
                }
            }
        }
        
        // Generate HTML response
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Student Information</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 20px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h3>Hi "+name+", welcome</h3>");
        out.println("</body>");
        out.println("</html>");
    }
    
}