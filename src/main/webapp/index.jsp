<html>
<body>
<%String msg=(String) request.getAttribute("msg"); %>
<center>
<h2>Admin Login</h2>
<form action="adminlogin">
<input placeholder="Enter Admin Emailid" name="emailid">
</br>
<input placeholder="Enter Admin Password" name="password">
</br>
<input type="submit">
</form>
<% if(msg!=null){ %>
<%= msg %>
<%} %>
</center>
</body>
</html>
