import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import domain.Student;
import domain.Programme;
import da.*;

@WebServlet("/StudentServlet")
public class StudentServlet2 extends HttpServlet {
    
    // Override the doGet method to handle the GET request from the HTML form
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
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
        int yearOfStudy = Integer.parseInt(request.getParameter("yearOfStudy"));
        
        ProgrammeDA programmeDA = new ProgrammeDA();
        Programme programmes = programmeDA.getRecord(programme);
        System.out.println(programmes);
        Student student = new Student(studentId,icNumber,name,level,programmes,yearOfStudy);
        System.out.println(student);
        StudentDA studentDA = new StudentDA();
        studentDA.addRecord(student);
        
        
        out.println("<h3>Student " + studentId+ " has been added to database</h3>");
    }
}