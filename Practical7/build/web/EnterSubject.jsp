<%-- 
    Document   : EnterSubject.jsp
    Created on : Apr 6, 2025, 6:01:48 PM
    Author     : htbac
--%>

<%@page import="java.util.List"%>
<%@page import="entity.Subject"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registration of Subject</title>
    </head>
    <body>
        <h1>Excel Tuition Center</h1>
        <form action="ConfirmRegister.jsp" method="post">
            <% String id = request.getParameter("id"); %>
            <div>
                <h2>Registration of Subjects</h2>
                <label>Student ID</label>
                <input type="text" name="id" value="<%=id%>">
                <label>Student Name</label>
                <input type="text" name="name">
                <label>MyKad Number</label>
                <input type="text" name="ic">
                <label>Contact Number</label>
                <input type="text" name="phone">
            </div>
            <div>
                <h2>Select Subjects</h2>
                <table>
                    <tr>
                        <th>Subject Code</th>
                        <th>Title</th>
                        <th>Fee (RM)</th>
                        <th>Select</th>
                    </tr>
                    <% Subject subjectService = new Subject();
                    List<Subject> subjects = subjectService.getAllSubjects();
                    for (Subject subject : subjects) { %>
                    <tr>
                        <td>
                            <%=subject.getSubjectCode()%>
                        </td>
                        <td>
                            <%=subject.getTitle()%>
                        </td>
                        <td>
                            <%=subject.getFee()%>
                        </td>
                        <td>
                            <input type="checkbox" value="<%=subject.getSubjectCode()%>" name="selectedSubject">
                        </td>
                    </tr>
                    <%
                    }  %>
                </table>
            </div>
                <button type="submit">Confirm Registration</button>
                <button type="reset">Reset</button>
        </form>
    </body>
</html>
