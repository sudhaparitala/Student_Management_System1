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
<center>
<%StudentDetails studentDetails=(StudentDetails)request.getAttribute("studentdetails") ;%>
<table border="1">
<tr>
<th>Student Name</th>
<th>Email id</th>
<th>Password</th>
<th>Mobile Number</th>
<th>Stream</th>
<th>Gender</th>
<th>Percentage</th>
</tr>
<tr>
<td><%=studentDetails.getStudentname()%></td>
<td><%=studentDetails.getStudentemailid()%></td>
<td><%=studentDetails.getPassword()%></td>
<td><%=studentDetails.getMobilenumber()%></td>
<td><%=studentDetails.getStream()%></td>
<td><%=studentDetails.getGender()%></td>
<td><%=studentDetails.getPercentage()%></td>
<td><form action="getstudentbyid">
<input value=<%=studentDetails.getStudentid() %> hidden="true" name="stuid">
<input type="submit" value="UPDATE">
</form>
</td>
<td>
<form action="deletestudentbyusingid">
<input value=<%=studentDetails.getStudentid() %> hidden="true" name="id">
<input type="submit" value="DELETE">
</form>
</td>
</tr>
</table>
</center>
</body>
</html>