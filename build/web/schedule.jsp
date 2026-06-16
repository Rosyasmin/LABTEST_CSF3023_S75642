<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 2:46:37 PM
    Author     : MP2-4
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- CRITICAL FIX: These two lines tell Tomcat how to parse your database loops and display format currency symbols --%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset =" UTF-8">
    <<title>Centralized Schedule</title>
</head>
<body>
    
    <<h2>Training Sessions Schedule</h2>
    
    <table border ="1">
        <tr>
            <th>ID</th>
            <th>Student Name</th>
            <th>Branch</th>
            <th>Lesson</th>
            <th>Status</th>
        </tr>
        
        <%
        List<SessionBean> list = (List<SessionBean>)request.getAttribute("sessionList");
        
        for(SessionBean session : list){
            %>
            
            <tr>
                <td><%= session.getSession_id() %></td>
                <td><%= session.getStudent_name() %></td>
                <td><%= session.getBranch_location() %></td>
                <td><%= session.getLesson_type() %></td>
                <td><%= session.getStatus() %></td>
            </tr>
            
            <%
                }
%>
</body>
