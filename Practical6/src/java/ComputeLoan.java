import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import domain.*;

public class ComputeLoan extends HttpServlet {
    
    // Override the doGet method to handle the GET request from the HTML form
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type
        response.setContentType("text/html");
        
        // Get the PrintWriter
        PrintWriter out = response.getWriter();
        
        // Get parameters from the form
        String amount = request.getParameter("amount");
        String rate = request.getParameter("rate");
        String year = request.getParameter("year");
        
        Loan loan = new Loan(Double.parseDouble(rate),Integer.parseInt(year), Double.parseDouble(amount));
        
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
        out.println("<h3>You entered following data</h3>");
        out.println("<p>Loan Amount: " + amount + "</p>");
        out.println("<p>Annual interest rate: " + rate + "</p>");
        out.println("<p>Number of year: " + year + "</p>");
        out.println("<p>Monthly payment: " + loan.getMonthlyPayment() + "</p>");
        out.println("<p>Total payment: " + loan.getTotalPayment() + "</p>");
        out.println("</body>");
        out.println("</html>");
    }
    
}