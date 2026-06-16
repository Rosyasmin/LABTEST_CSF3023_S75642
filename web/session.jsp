<%-- 
    Document   : session
    Created on : 16 Jun 2026, 2:42:35 PM
    Author     : MP2-4
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
</head>
<body>

<h2>Login</h2>

<%
String msg = request.getParameter("msg");
if(msg != null){
    out.println("<p style='color:red;'>" + msg + "</p>");
}
%>

<form action="BookSessionServlet" method="post">

    Student Name: <input type="text" name="student_name" required><br><br>

    Branch Location: <select name="branch_location">
        <option>Kuala Lumpur</option>
        <option>Penang</option>
        <option>Johor</option>
    <br><br>
    
    Lesson Type: <select name="lesson_type">
        <option>Manual Car</option>
        <option>Automatic Car</option>
        <option>Motorcycle</option>
    <br><br>

    <input type="submit" value="Book Session">

</form>

</body>
</html>