<%-- 
    Document   : bmi
    Created on : Mar 15, 2025, 1:07:15 PM
    Author     : htbac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Check your BMI</h1>
        <form method="POST" action="bmi.jsp"  >
            <label>Height(in metres)</label><input type="text" name="height"><br>
            <label>Weight(in kilograms)</label><input type="text" name="weight"><br>
            <button type="submit">Compute BMI</button>
            <button type="reset">Reset</button>
        </form>
        <%
            String heightStr = request.getParameter("height");
            String weightStr = request.getParameter("weight");
            double bmi = 0;

            if (heightStr != null && weightStr != null) {
                try {
                    double height = Double.parseDouble(heightStr);
                    double weight = Double.parseDouble(weightStr);
                    System.out.println(height);
                    System.out.println(weight);
                    if (height > 0 && weight > 0) {
                        bmi = weight / (height * height);
                        String category = "";

                        // Determine BMI Category
                        if (bmi < 18.5) {
                            category = "Underweight";
                        } else if (bmi < 24.9) {
                            category = "Normal weight";
                        } else if (bmi < 29.9) {
                            category = "Overweight";
                        } else {
                            category = "Obese";
                        }
        %>
                        <h2>Your BMI: <%= String.format("%.2f", bmi) %></h2>
                        <h3>Category: <%= category %></h3>
        <%
                    } else {
        %>
                        <h2 style="color:red;">Please enter valid positive values.</h2>
        <%
                    }
                } catch (NumberFormatException e) {
        %>
                    <h2 style="color:red;">Invalid input! Please enter numerical values.</h2>
        <%
                }
            }
        %>
    </body>
</html>
