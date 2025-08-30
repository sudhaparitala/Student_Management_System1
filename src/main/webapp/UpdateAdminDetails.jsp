<%@page import="com.student.entity.AdminDetails"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
AdminDetails adminDetails=(AdminDetails)request.getAttribute("adminByUsingId");
%>
<center>
<h3>Update Admin Details</h3>
<form action="updateadmindetails">
<input value=<%=adminDetails.getId()%> hidden="true" name="id">
<input value=<%=adminDetails.getAdminemailid()%> name="adminemailid">
<br>
<input value=<%=adminDetails.getPassword()%> name="password">
<br>
<input value=<%=adminDetails.getRole()%> name="role">
<br>
<input type="submit">
</form>
</center>

</body>
</html>