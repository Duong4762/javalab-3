<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
</head>
<body>
    <h1>Welcome to Book Management System</h1>
    
    <p><a href="<%= request.getContextPath() %>/login.jsp">Login</a></p>
    <p><a href="<%= request.getContextPath() %>/register.jsp">Register</a></p>
</body>
</html>
