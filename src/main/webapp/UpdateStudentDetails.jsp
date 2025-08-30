<%@page import="com.student.entity.StudentDetails"%>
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
StudentDetails studentDetails=(StudentDetails)request.getAttribute("studentByUsingId");
%>
<center>
<h3>Update Student Details</h3>
<form action="registration1">
<input value=<%=studentDetails.getStudentid() %> hidden="true" name="id">
<input value=<%=studentDetails.getStudentname() %> name="studentname">
<br>
<input value=<%=studentDetails.getStudentemailid()%> name="studentemailid">
<br>
<input value=<%=studentDetails.getPassword() %> name="password">
<br>
<input value=<%=studentDetails.getMobilenumber() %> name="mobilenumber">
<br>
<input value=<%=studentDetails.getStream() %> name="stream">
<br>
<input value=<%=studentDetails.getGender() %> name="gender">
<br>
<input value=<%=studentDetails.getPercentage() %> name="percentage">
<br>
<input type="submit">
</form>
</center>
</body>
</html>