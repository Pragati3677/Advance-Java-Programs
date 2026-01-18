<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="conn.example.Student" %>
<%
    Student s = (Student) request.getAttribute("studentData");
%>

<h2>Student Details</h2>
<p><b>Name:</b> <%= s.getName() %></p>
<p><b>Course:</b> <%= s.getCourse() %></p>
<br>
<a href="index.jsp">Go Back</a>
</body>
</html>