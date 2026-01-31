import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

public class ConfirmLoan extends HttpServlet {
    
    // Override the doGet method to handle the GET request from the HTML form
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type
        response.setContentType("text/html");
        
        // Get the PrintWriter
        PrintWriter out = response.getWriter();
        
        // Get parameters from the form
        String amount = request.getParameter("amount");
        String rate = request.getParameter("rate");
        String year = request.getParameter("year");
        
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
        out.println("<form action='ComputeLoan' method='post'>");
        out.println("<input type='hidden' name='amount' value='"+amount + "'>");
        out.println("<input type='hidden' name='rate' value='"+rate + "'>");
        out.println("<input type='hidden' name='year' value='"+year + "'>");
        out.println("<button type='submit'>Confirm</button>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }
    
}