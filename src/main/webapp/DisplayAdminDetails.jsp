<%@page import="com.student.entity.AdminDetails"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center><h3>All Admin Details</h3>
<form action="filterData">
<input placeholder="Enter Admin Role" name="adminrole">
<input type="submit">
</form>
<%List<AdminDetails>list=(List<AdminDetails>)request.getAttribute("alladmindetails");
%>
<table border="1">
<tr>
<th>Emailid</th>
<th>Password</th>
<th>Role</th>
</tr>
<%
for(AdminDetails adminDetails:list){
%>
<tr>
<td><%=adminDetails.getAdminemailid()%></td>
<td><%=adminDetails.getPassword()%></td>
<td><%=adminDetails.getRole()%></td>
<td><form action="getadminbyid">
<input value=<%=adminDetails.getId() %> hidden="true" name="adminid">
<input type="submit" value="UPDATE">
</form>
</td>
<td>
<form action="deleteadminbyusingid">
<input value=<%=adminDetails.getId() %> hidden="true" name="id">
<input type="submit" value="DELETE">
</form>
</td>
</tr>
<%
}
%>
</table>
</center>
</body>
</html>