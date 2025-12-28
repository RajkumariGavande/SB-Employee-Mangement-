<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>login page</title>
</head>
<body style="background: yellow;">
 <h2 style="text-align: center; color: blue;">'''''WELCOME EMPLOYEE LOGIN FORM'''''</h2>
 <br><br>
 <hr>
 <form action="login" method="post">
 <div style="text-align: center;color:orange;">
 <label>USERNAME:</label>
 <input type="text" name="username" required="required"><br><br>
 <label>PASSWORD:</label>
 <input type="password" name="password" required="required"><br><br>
<input type="submit" value="SIGN IN">
 </div>
 </form>
</body>
</html>