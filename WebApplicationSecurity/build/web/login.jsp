<%-- 
    Document   : login
    Created on : Apr 12, 2025, 12:36:36 PM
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
        <form action="j_security_check" method="post">
            Username: <input type="text" name="j_username"><br>
            Password: <input type="password" name="j_password">
            <input type="submit" value="Login"/>
        </form>
    </body>
</html>
