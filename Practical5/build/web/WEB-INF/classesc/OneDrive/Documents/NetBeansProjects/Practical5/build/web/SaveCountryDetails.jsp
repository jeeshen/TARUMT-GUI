<%-- 
    Document   : SaveCountryDetails
    Created on : Mar 16, 2025, 5:56:10 PM
    Author     : htbac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="countryy.Country, countryy.CountriesDA" %>
<% if (request.getParameter("name") != null) {
        Country country = new Country(request.getParameter("name"), request.getParameter("fullName"), request.getParameter("capital"));
        CountriesDA countryDA = new CountriesDA();
        countryDA.addRecord(country);
    }

%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Successfully added</h1>
    </body>
</html>
