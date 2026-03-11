<%-- 
    Document   : login
    Created on : Jan 16, 2026, 3:25:55 PM
    Author     : quyt2
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <form action="MainController"method = "POST">
            UserID: <input type="text" name="userID" required=""></br>
            Password: <input type="password" name="password" required =""> </br><!-- comment -->
            <input type="submit" name="action" value="Login"/>
            <input type="reset" name="Reset"/>
            <a href="register.jsp">Create new User</a></br>
            <%
                String error = (String) request.getAttribute("ERROR");
                if(error==null) error = "";
            %>
            <h3 style="color: red;"> <%= error %> </h3>
        </form>
    </body>
</html>
