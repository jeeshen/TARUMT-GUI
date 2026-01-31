import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    
    // Override the doGet method to handle the GET request from the HTML form
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type
        response.setContentType("text/html");
        
        // Get the PrintWriter
        PrintWriter out = response.getWriter();
        
        // Get parameters from the form
        String studentId = request.getParameter("studentId");
        String icNumber = request.getParameter("icNumber");
        String name = request.getParameter("name");
        String level = request.getParameter("level");
        String programme = request.getParameter("programme");
        String yearOfStudy = request.getParameter("yearOfStudy");
        
        // Determine the programme code (Example: ISE = 1A)
        String programmeCode = determineProgrammeCode(programme);
        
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
        out.println("<h3>localhost</h3>");
        out.println("<p>Student ID: " + studentId + "</p>");
        out.println("<p>IC number: " + icNumber + "</p>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Level: " + level + "</p>");
        out.println("<p>Programme code: " + programmeCode + "</p>");
        out.println("<p>Year of study: " + yearOfStudy + "</p>");
        out.println("</body>");
        out.println("</html>");
        
        Cookie userCookie = new Cookie("username", name);
        userCookie.setMaxAge(24*60*60);
        response.addCookie(userCookie);
    }
    
    // Helper method to determine programme code
    private String determineProgrammeCode(String programme) {
        if (programme.contains("Information Systems")) {
            return "1A";
        } else if (programme.contains("Computer Science")) {
            return "2B";
        } else if (programme.contains("Software Engineering")) {
            return "3C";
        } else if (programme.contains("Data Science")) {
            return "4D";
        } else {
            return "NA";
        }
    }
}