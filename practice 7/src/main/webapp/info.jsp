<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>This is jsp page </title>
</head>
<body>
<%
String name = request.getParameter("name");
	if(name == null){
%>
<form method = "post">
name : <input type = "text" name = "name">
<input type = "submit" value="submit">
</form>
<%
	}
	else{
	out.println("Welcome :"+name);
	}
%>
</body>
</html>