<!DOCTYPE html>
<html>
    <head>
        <title>Factorial Table</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    </head>
    <body>
        <h1>Factorial Table</h1>
        <table border ="1">
            <tr>
                <td>
                    Number
                </td>
            </tr>
            <% int result = 1; %>
            <% for (int i =1; i<10; i++) {
                result *= i;
            %>
            <tr>
                <td>
                    <%=1%>
                </td>
                <td>
                    <%=result%>
                </td>
                <%}%>
            </tr>
        </table>
    </body>
</html>
