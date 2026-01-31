<%-- 
    Document   : EnterSubject.jsp
    Created on : Apr 6, 2025, 6:01:48 PM
    Author     : htbac
--%>

<%@page import="entity.Student"%>
<%@page import="entity.RegisteredSubject"%>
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
        <% 
            String name = request.getParameter("name"); 
            String id = request.getParameter("id"); 
            String[] subject = request.getParameterValues("subject");
            for (String sub : subject) {
                RegisteredSubject registersub = new RegisteredSubject(new Subject(sub));
            }
            Subject subb = new Subject();
            Student student = new Student(id);
            Registration register = new Registration(student.getId(), subb.getRegisteredSubjectList());

        %>
        <div>
            <h2>Student Registration Detail</h2>
            <h3>Student: <%=name+" ["+id+"]"%></h3>
            <h3>Student: <%=register.getRegId()%></h3>
        </div>
        <div>
            <h2>Select Subjects</h2>
            <table>
                <tr>
                    <th>No</th>
                    <th>Subject Code</th>
                    <th>Title</th>
                    <th>Fee (RM)</th>
                </tr>
                <%
                int count = 1;
                for (RegisteredSubject subjectss : subb.getRegisteredSubjectList()) { %>
                <tr>
                    <td>
                        <%=count%>
                    </td>
                    <td>
                        <%=subjectss.getSubjectCode().getSubjectCode()%>
                    </td>
                    <td>
                        <%=subjectss.getSubjectCode().getTitle()%>
                    </td>
                    <td>
                        <%=subjectss.getSubjectCode().getFee()%>
                    </td>
                </tr>
                <% count++;
                }  %>
            </table>
            <h2>Total Amount Due: RM<%=register.getRegistrationTotal()%></h2>
        </div>
    </body>
</html>
