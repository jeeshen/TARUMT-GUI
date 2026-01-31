<%-- 
    Document   : GetCountryDetails
    Created on : Mar 16, 2025, 5:37:24 PM
    Author     : htbac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <% 
            if (request.getParameter("name") != null) { 
        %>
            <h2>Confirmation</h2>
            <form method="post" action="SaveCountryDetails.jsp">
                <p>Name: <%= request.getParameter("name") %></p>
                <p>Official Name: <%= request.getParameter("fullName") %></p>
                <p>Capital: <%= request.getParameter("capital") %></p>
                <input type='hidden' name="name" value="<%= request.getParameter("name") %>">
                <input type='hidden' name="fullName" value="<%= request.getParameter("fullName") %>">
                <input type='hidden' name="capital" value="<%= request.getParameter("capital") %>">
                <button type="submit">Submit</button>
            </form>
        <% 
            } else { 
        %>
            <jsp:include page="AddCountry.html" />
        <% 
            } 
        %>

    </body>
</html>
